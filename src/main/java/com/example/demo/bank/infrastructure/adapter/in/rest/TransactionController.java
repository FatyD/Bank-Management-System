package com.example.demo.bank.infrastructure.adapter.in.rest;

import com.example.demo.bank.application.dto.ForexTransferRequest;
import com.example.demo.bank.application.dto.LocalTransferRequest;
import com.example.demo.bank.application.dto.TransactionResponse;
import com.example.demo.bank.application.mapper.BankDtoMapper;
import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.ports.in.PerformForexTransferUseCase;
import com.example.demo.bank.domain.ports.in.PerformLocalTransferUseCase;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final PerformLocalTransferUseCase localTransferUseCase;
    private final PerformForexTransferUseCase forexTransferUseCase;

    public TransactionController(PerformLocalTransferUseCase localTransferUseCase,
                                 PerformForexTransferUseCase forexTransferUseCase) {
        this.localTransferUseCase = localTransferUseCase;
        this.forexTransferUseCase = forexTransferUseCase;
    }

    @PostMapping("/local")
    public ResponseEntity<TransactionResponse> localTransfer(@Valid @RequestBody LocalTransferRequest request) {
        PerformLocalTransferUseCase.LocalTransferCommand command =
                new PerformLocalTransferUseCase.LocalTransferCommand(
                        request.getFromAccountId(),
                        request.getToAccountId(),
                        request.getAmount(),
                        request.getInitiatedByUserId()
                );
        Transaction transaction = localTransferUseCase.perform(command);
        TransactionResponse response = BankDtoMapper.toTransactionResponse(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/forex")
    public ResponseEntity<TransactionResponse> forexTransfer(@Valid @RequestBody ForexTransferRequest request) {
        PerformForexTransferUseCase.ForexTransferCommand command =
                new PerformForexTransferUseCase.ForexTransferCommand(
                        request.getFromAccountId(),
                        request.getToAccountId(),
                        request.getAmount(),
                        request.getInitiatedByUserId()
                );
        Transaction transaction = forexTransferUseCase.perform(command);
        TransactionResponse response = BankDtoMapper.toTransactionResponse(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}

