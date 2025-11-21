package com.example.demo.bank.domain.model;

import java.time.LocalDate;
import java.util.List;

public class Statement {

    private final String accountNumber;
    private final LocalDate from;
    private final LocalDate to;
    private final List<Transaction> transactions;

    public Statement(String accountNumber, LocalDate from, LocalDate to, List<Transaction> transactions) {
        this.accountNumber = accountNumber;
        this.from = from;
        this.to = to;
        this.transactions = transactions;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public LocalDate getFrom() {
        return from;
    }

    public LocalDate getTo() {
        return to;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }
}

