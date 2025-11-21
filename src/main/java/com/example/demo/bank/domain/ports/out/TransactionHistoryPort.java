package com.example.demo.bank.domain.ports.out;

import com.example.demo.bank.domain.model.Transaction;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface TransactionHistoryPort {

    void save(Transaction transaction);

    List<Transaction> findByAccountAndPeriod(UUID accountId, LocalDate from, LocalDate to);
}

