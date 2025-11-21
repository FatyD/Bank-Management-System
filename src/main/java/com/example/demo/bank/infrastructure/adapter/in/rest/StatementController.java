package com.example.demo.bank.infrastructure.adapter.in.rest;

import com.example.demo.bank.domain.model.Statement;
import com.example.demo.bank.domain.ports.in.GenerateStatementUseCase;
import com.example.demo.bank.domain.ports.out.PdfExporterPort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequestMapping("/api/statements")
public class StatementController {

    private final GenerateStatementUseCase generateStatementUseCase;
    private final PdfExporterPort pdfExporterPort;

    public StatementController(GenerateStatementUseCase generateStatementUseCase,
                               PdfExporterPort pdfExporterPort) {
        this.generateStatementUseCase = generateStatementUseCase;
        this.pdfExporterPort = pdfExporterPort;
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<byte[]> getStatement(
            @PathVariable UUID accountId,
            @RequestParam("from") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
            @RequestParam("to") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {

        GenerateStatementUseCase.StatementQuery query =
                new GenerateStatementUseCase.StatementQuery(accountId, from, to);
        Statement statement = generateStatementUseCase.generate(query);
        byte[] pdf = pdfExporterPort.exportStatement(statement);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        String filename = "statement-" + statement.getAccountNumber() + "-" + from + "-" + to + ".pdf";
        headers.setContentDispositionFormData("attachment", filename);

        return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
    }
}

