package com.example.demo.bank.application.service;

import com.example.demo.bank.domain.exception.AccountNotFoundException;
import com.example.demo.bank.domain.exception.InsufficientBalanceException;
import com.example.demo.bank.domain.exception.UserBlockedException;
import com.example.demo.bank.domain.exception.UserNotFoundException;
import com.example.demo.bank.domain.model.BankAccount;
import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Money;
import com.example.demo.bank.domain.model.Statement;
import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.model.TransactionStatus;
import com.example.demo.bank.domain.model.TransactionType;
import com.example.demo.bank.domain.model.User;
import com.example.demo.bank.domain.model.UserStatus;
import com.example.demo.bank.domain.ports.in.GenerateStatementUseCase;
import com.example.demo.bank.domain.ports.in.PerformForexTransferUseCase;
import com.example.demo.bank.domain.ports.in.PerformLocalTransferUseCase;
import com.example.demo.bank.domain.ports.out.AccountRepositoryPort;
import com.example.demo.bank.domain.ports.out.FxRateProviderPort;
import com.example.demo.bank.domain.ports.out.TransactionHistoryPort;
import com.example.demo.bank.domain.ports.out.UserRepositoryPort;
import com.example.demo.bank.infrastructure.aop.LogTransaction;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class TransactionService implements PerformLocalTransferUseCase, PerformForexTransferUseCase, GenerateStatementUseCase {

    private final UserRepositoryPort userRepository;
    private final AccountRepositoryPort accountRepository;
    private final TransactionHistoryPort transactionHistoryPort;
    private final FxRateProviderPort fxRateProviderPort;

    public TransactionService(UserRepositoryPort userRepository,
                              AccountRepositoryPort accountRepository,
                              TransactionHistoryPort transactionHistoryPort,
                              FxRateProviderPort fxRateProviderPort) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
        this.transactionHistoryPort = transactionHistoryPort;
        this.fxRateProviderPort = fxRateProviderPort;
    }

    @Override
    @LogTransaction(type = TransactionType.LOCAL)
    public Transaction perform(PerformLocalTransferUseCase.LocalTransferCommand command) {
        User user = requireActiveUser(command.initiatedByUserId());
        BankAccount from = accountRepository.findById(command.fromAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Source account not found: " + command.fromAccountId()));
        BankAccount to = accountRepository.findById(command.toAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Target account not found: " + command.toAccountId()));

        if (from.getCurrency() != to.getCurrency()) {
            throw new IllegalArgumentException("Local transfer requires same currency accounts");
        }

        Money amount = new Money(command.amount(), from.getCurrency());
        ensureSufficientBalance(from, amount);

        from.setBalance(from.getBalance().subtract(amount));
        to.setBalance(to.getBalance().add(amount));

        accountRepository.save(from);
        accountRepository.save(to);

        return new Transaction(
                UUID.randomUUID(),
                from.getId(),
                to.getId(),
                amount,
                null,
                TransactionType.LOCAL,
                TransactionStatus.COMPLETED,
                LocalDateTime.now(),
                "Local transfer by user " + user.getId()
        );
    }

    @Override
    @LogTransaction(type = TransactionType.FOREX)
    public Transaction perform(PerformForexTransferUseCase.ForexTransferCommand command) {
        User user = requireActiveUser(command.initiatedByUserId());
        BankAccount from = accountRepository.findById(command.fromAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Source account not found: " + command.fromAccountId()));
        BankAccount to = accountRepository.findById(command.toAccountId())
                .orElseThrow(() -> new AccountNotFoundException("Target account not found: " + command.toAccountId()));

        CurrencyCode fromCurrency = from.getCurrency();
        CurrencyCode toCurrency = to.getCurrency();

        if (fromCurrency == toCurrency) {
            throw new IllegalArgumentException("Forex transfer requires different currency accounts");
        }

        Money sourceAmount = new Money(command.amount(), fromCurrency);
        ensureSufficientBalance(from, sourceAmount);

        BigDecimal rate = fxRateProviderPort.getRate(fromCurrency, toCurrency);
        BigDecimal targetAmountValue = command.amount().multiply(rate);
        Money targetAmount = new Money(targetAmountValue, toCurrency);

        from.setBalance(from.getBalance().subtract(sourceAmount));
        to.setBalance(to.getBalance().add(targetAmount));

        accountRepository.save(from);
        accountRepository.save(to);

        return new Transaction(
                UUID.randomUUID(),
                from.getId(),
                to.getId(),
                sourceAmount,
                targetAmount,
                TransactionType.FOREX,
                TransactionStatus.COMPLETED,
                LocalDateTime.now(),
                "Forex transfer by user " + user.getId()
        );
    }

    @Override
    public Statement generate(GenerateStatementUseCase.StatementQuery query) {
        BankAccount account = accountRepository.findById(query.accountId())
                .orElseThrow(() -> new AccountNotFoundException("Account not found: " + query.accountId()));
        LocalDate from = query.from();
        LocalDate to = query.to();
        List<Transaction> transactions = transactionHistoryPort.findByAccountAndPeriod(account.getId(), from, to);
        return new Statement(account.getAccountNumber(), from, to, transactions);
    }

    private User requireActiveUser(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFoundException("User not found: " + userId));
        if (user.getStatus() == UserStatus.BLOCKED) {
            throw new UserBlockedException("User is blocked: " + userId);
        }
        return user;
    }

    private void ensureSufficientBalance(BankAccount account, Money amount) {
        if (account.getBalance().getAmount().compareTo(amount.getAmount()) < 0) {
            throw new InsufficientBalanceException("Insufficient balance on account: " + account.getId());
        }
    }
}
