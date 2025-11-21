package com.example.demo.bank.infrastructure.adapter.out.mongo;

import com.example.demo.bank.domain.model.CurrencyCode;
import com.example.demo.bank.domain.model.Money;
import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.ports.out.TransactionHistoryPort;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
public class MongoTransactionHistoryAdapter implements TransactionHistoryPort {

    private final TransactionDocumentRepository repository;

    public MongoTransactionHistoryAdapter(TransactionDocumentRepository repository) {
        this.repository = repository;
    }

    @Override
    public void save(Transaction transaction) {
        TransactionDocument document = new TransactionDocument();
        document.setFromAccountId(transaction.getFromAccountId());
        document.setToAccountId(transaction.getToAccountId());
        if (transaction.getSourceAmount() != null) {
            document.setSourceAmount(transaction.getSourceAmount().getAmount());
            document.setSourceCurrency(transaction.getSourceAmount().getCurrency().name());
        }
        if (transaction.getTargetAmount() != null) {
            document.setTargetAmount(transaction.getTargetAmount().getAmount());
            document.setTargetCurrency(transaction.getTargetAmount().getCurrency().name());
        }
        document.setType(transaction.getType());
        document.setStatus(transaction.getStatus());
        document.setOccurredAt(transaction.getOccurredAt());
        document.setDescription(transaction.getDescription());

        repository.save(document);
    }

    @Override
    public List<Transaction> findByAccountAndPeriod(UUID accountId, LocalDate from, LocalDate to) {
        LocalDateTime fromDateTime = from.atStartOfDay();
        LocalDateTime toDateTime = LocalDateTime.of(to, LocalTime.MAX);
        List<TransactionDocument> documents = repository
                .findByFromAccountIdOrToAccountIdAndOccurredAtBetween(accountId, accountId, fromDateTime, toDateTime);
        return documents.stream()
                .map(this::toDomain)
                .collect(Collectors.toList());
    }

    private Transaction toDomain(TransactionDocument doc) {
        Money source = null;
        if (doc.getSourceAmount() != null && doc.getSourceCurrency() != null) {
            source = new Money(doc.getSourceAmount(), CurrencyCode.valueOf(doc.getSourceCurrency()));
        }
        Money target = null;
        if (doc.getTargetAmount() != null && doc.getTargetCurrency() != null) {
            target = new Money(doc.getTargetAmount(), CurrencyCode.valueOf(doc.getTargetCurrency()));
        }
        return new Transaction(
                null,
                doc.getFromAccountId(),
                doc.getToAccountId(),
                source,
                target,
                doc.getType(),
                doc.getStatus(),
                doc.getOccurredAt(),
                doc.getDescription()
        );
    }
}

