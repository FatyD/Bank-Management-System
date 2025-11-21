package com.example.demo.bank.domain.ports.out;

import com.example.demo.bank.domain.model.Statement;

public interface PdfExporterPort {

    byte[] exportStatement(Statement statement);
}

