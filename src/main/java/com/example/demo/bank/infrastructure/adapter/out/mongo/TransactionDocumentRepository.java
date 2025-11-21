package com.example.demo.bank.infrastructure.adapter.out.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface TransactionDocumentRepository extends MongoRepository<TransactionDocument, String> {

    List<TransactionDocument> findByFromAccountIdOrToAccountIdAndOccurredAtBetween(
            UUID fromAccountId,
            UUID toAccountId,
            LocalDateTime from,
            LocalDateTime to
    );
}

