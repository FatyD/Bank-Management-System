package com.example.demo.bank.domain.ports.out;

import com.example.demo.bank.domain.model.BankAccount;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepositoryPort {

    BankAccount save(BankAccount account);

    Optional<BankAccount> findById(UUID id);
}

