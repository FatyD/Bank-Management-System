package com.example.demo.bank.domain.model;

import java.util.UUID;

public class BankAccount {

    private UUID id;
    private String accountNumber;
    private Money balance;
    private CurrencyCode currency;
    private UUID ownerId;

    public BankAccount(UUID id, String accountNumber, Money balance, CurrencyCode currency, UUID ownerId) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.currency = currency;
        this.ownerId = ownerId;
    }

    public UUID getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public Money getBalance() {
        return balance;
    }

    public void setBalance(Money balance) {
        this.balance = balance;
    }

    public CurrencyCode getCurrency() {
        return currency;
    }

    public UUID getOwnerId() {
        return ownerId;
    }
}

