package com.example.demo.bank.infrastructure.adapter.out.postgres;

import com.example.demo.bank.domain.model.BankAccount;
import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Money;
import com.example.demo.bank.domain.ports.out.AccountRepositoryPort;
import com.example.demo.bank.infrastructure.adapter.out.postgres.entity.BankAccountEntity;
import com.example.demo.bank.infrastructure.adapter.out.postgres.repository.BankAccountJpaRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Component
public class AccountRepositoryAdapter implements AccountRepositoryPort {

    private final BankAccountJpaRepository bankAccountJpaRepository;

    public AccountRepositoryAdapter(BankAccountJpaRepository bankAccountJpaRepository) {
        this.bankAccountJpaRepository = bankAccountJpaRepository;
    }

    @Override
    public BankAccount save(BankAccount account) {
        UUID id = account.getId() != null ? account.getId() : UUID.randomUUID();
        BankAccountEntity entity = toEntity(id, account);
        BankAccountEntity saved = bankAccountJpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<BankAccount> findById(UUID id) {
        return bankAccountJpaRepository.findById(id).map(this::toDomain);
    }

    private BankAccountEntity toEntity(UUID id, BankAccount account) {
        BigDecimal balanceValue = account.getBalance() != null ? account.getBalance().getAmount() : BigDecimal.ZERO;
        CurrencyCode currency = account.getCurrency();
        return new BankAccountEntity(
                id,
                account.getAccountNumber(),
                balanceValue,
                currency,
                account.getOwnerId()
        );
    }

    private BankAccount toDomain(BankAccountEntity entity) {
        Money balance = new Money(entity.getBalance(), entity.getCurrency());
        return new BankAccount(
                entity.getId(),
                entity.getAccountNumber(),
                balance,
                entity.getCurrency(),
                entity.getOwnerId()
        );
    }
}

