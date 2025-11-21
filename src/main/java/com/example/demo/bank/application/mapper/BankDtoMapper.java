package com.example.demo.bank.application.mapper;

import com.example.demo.bank.application.dto.TransactionResponse;
import com.example.demo.bank.application.dto.UserResponse;
import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.model.User;

public final class BankDtoMapper {

    private BankDtoMapper() {
    }

    public static UserResponse toUserResponse(User user) {
        UserResponse dto = new UserResponse();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setRole(user.getRole());
        dto.setStatus(user.getStatus());
        return dto;
    }

    public static TransactionResponse toTransactionResponse(Transaction transaction) {
        TransactionResponse dto = new TransactionResponse();
        dto.setId(transaction.getId());
        dto.setFromAccountId(transaction.getFromAccountId());
        dto.setToAccountId(transaction.getToAccountId());
        if (transaction.getSourceAmount() != null) {
            dto.setSourceAmount(transaction.getSourceAmount().getAmount());
            dto.setSourceCurrency(transaction.getSourceAmount().getCurrency());
        }
        if (transaction.getTargetAmount() != null) {
            dto.setTargetAmount(transaction.getTargetAmount().getAmount());
            dto.setTargetCurrency(transaction.getTargetAmount().getCurrency());
        }
        dto.setType(transaction.getType());
        dto.setStatus(transaction.getStatus());
        dto.setOccurredAt(transaction.getOccurredAt());
        dto.setDescription(transaction.getDescription());
        return dto;
    }

    public static CurrencyCode parseCurrency(String currencyCode) {
        return CurrencyCode.valueOf(currencyCode.toUpperCase());
    }
}

