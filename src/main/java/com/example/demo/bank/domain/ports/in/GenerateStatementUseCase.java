package com.example.demo.bank.domain.ports.in;

import com.example.demo.bank.domain.model.Statement;

import java.time.LocalDate;
import java.util.UUID;

public interface GenerateStatementUseCase {

    record StatementQuery(
            UUID accountId,
            LocalDate from,
            LocalDate to
    ) {
    }

    Statement generate(StatementQuery query);
}

