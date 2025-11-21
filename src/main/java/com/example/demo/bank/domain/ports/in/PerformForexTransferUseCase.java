package com.example.demo.bank.domain.ports.in;

import com.example.demo.bank.domain.model.Transaction;

import java.math.BigDecimal;
import java.util.UUID;

public interface PerformForexTransferUseCase {

    record ForexTransferCommand(
            UUID fromAccountId,
            UUID toAccountId,
            BigDecimal amount,
            UUID initiatedByUserId
    ) {
    }

    Transaction perform(ForexTransferCommand command);
}

