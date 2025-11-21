package com.example.demo.bank.domain.ports.in;

import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Role;
import com.example.demo.bank.domain.model.User;

import java.math.BigDecimal;

public interface RegisterUserUseCase {

    record RegisterUserCommand(
            String username,
            String email,
            String rawPassword,
            Role role,
            CurrencyCode currency,
            BigDecimal initialDeposit
    ) {
    }

    User register(RegisterUserCommand command);
}

