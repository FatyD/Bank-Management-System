package com.example.demo.bank.domain.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Transaction {

    private UUID id;
    private UUID fromAccountId;
    private UUID toAccountId;
    private Money sourceAmount;
    private Money targetAmount;
    private TransactionType type;
    private TransactionStatus status;
    private LocalDateTime occurredAt;
    private String description;

    public Transaction(UUID id,
                       UUID fromAccountId,
                       UUID toAccountId,
                       Money sourceAmount,
                       Money targetAmount,
                       TransactionType type,
                       TransactionStatus status,
                       LocalDateTime occurredAt,
                       String description) {
        this.id = id;
        this.fromAccountId = fromAccountId;
        this.toAccountId = toAccountId;
        this.sourceAmount = sourceAmount;
        this.targetAmount = targetAmount;
        this.type = type;
        this.status = status;
        this.occurredAt = occurredAt;
        this.description = description;
    }

    public UUID getId() {
        return id;
    }

    public UUID getFromAccountId() {
        return fromAccountId;
    }

    public UUID getToAccountId() {
        return toAccountId;
    }

    public Money getSourceAmount() {
        return sourceAmount;
    }

    public Money getTargetAmount() {
        return targetAmount;
    }

    public void setTargetAmount(Money targetAmount) {
        this.targetAmount = targetAmount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }

    public String getDescription() {
        return description;
    }
}

