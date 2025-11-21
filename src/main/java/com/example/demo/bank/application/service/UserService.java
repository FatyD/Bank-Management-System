package com.example.demo.bank.application.service;

import com.example.demo.bank.domain.exception.UserNotFoundException;
import com.example.demo.bank.domain.model.BankAccount;
import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Money;
import com.example.demo.bank.domain.model.Role;
import com.example.demo.bank.domain.model.User;
import com.example.demo.bank.domain.model.UserStatus;
import com.example.demo.bank.domain.ports.in.BlockUserUseCase;
import com.example.demo.bank.domain.ports.in.RegisterUserUseCase;
import com.example.demo.bank.domain.ports.out.AccountRepositoryPort;
import com.example.demo.bank.domain.ports.out.UserRepositoryPort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.UUID;

@Service
public class UserService implements RegisterUserUseCase, BlockUserUseCase {

    private final UserRepositoryPort userRepository;
    private final AccountRepositoryPort accountRepository;

    public UserService(UserRepositoryPort userRepository, AccountRepositoryPort accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public User register(RegisterUserCommand command) {
        UUID userId = UUID.randomUUID();
        UUID accountId = UUID.randomUUID();

        Money initialBalance = new Money(
                command.initialDeposit() != null ? command.initialDeposit() : BigDecimal.ZERO,
                command.currency()
        );

        BankAccount account = new BankAccount(
                accountId,
                generateAccountNumber(),
                initialBalance,
                command.currency(),
                userId
        );

        User user = new User(
                userId,
                command.username(),
                command.email(),
                encodePassword(command.rawPassword()),
                command.role() != null ? command.role() : Role.CUSTOMER,
                UserStatus.ACTIVE,
                account
        );

        accountRepository.save(account);
        return userRepository.save(user);
    }

    @Override
    public void block(BlockUserCommand command) {
        User user = userRepository.findById(command.userId())
                .orElseThrow(() -> new UserNotFoundException("User not found: " + command.userId()));
        user.setStatus(UserStatus.BLOCKED);
        userRepository.save(user);
    }

    private String generateAccountNumber() {
        return "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String encodePassword(String rawPassword) {
        if (rawPassword == null) {
            return "";
        }
        // Simple placeholder encoding – not for production use
        return "{noop}" + rawPassword;
    }
}

