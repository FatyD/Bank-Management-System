package com.example.demo.bank.domain.ports.in;

import com.example.demo.bank.domain.model.Transaction;

import java.math.BigDecimal;
import java.util.UUID;

public interface PerformLocalTransferUseCase {

    record LocalTransferCommand(
            UUID fromAccountId,
            UUID toAccountId,
            BigDecimal amount,
            UUID initiatedByUserId
    ) {
    }

    Transaction perform(LocalTransferCommand command);
}

