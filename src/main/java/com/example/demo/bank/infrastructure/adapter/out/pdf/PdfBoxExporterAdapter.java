package com.example.demo.bank.infrastructure.adapter.out.pdf;

import com.example.demo.bank.domain.model.Statement;
import com.example.demo.bank.domain.model.Transaction;
import com.example.demo.bank.domain.ports.out.PdfExporterPort;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

@Component
public class PdfBoxExporterAdapter implements PdfExporterPort {

    @Override
    public byte[] exportStatement(Statement statement) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage(PDRectangle.A4);
            document.addPage(page);

            float margin = 50;
            float yStart = page.getMediaBox().getHeight() - margin;
            float y = yStart;

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 16);
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText("Account Statement");
                contentStream.endText();

                contentStream.setFont(PDType1Font.HELVETICA, 12);
                y -= 25;

                contentStream.beginText();
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText("Account: " + statement.getAccountNumber());
                contentStream.endText();

                y -= 15;
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText("Period: " + statement.getFrom() + " to " + statement.getTo());
                contentStream.endText();

                y -= 25;
                contentStream.beginText();
                contentStream.newLineAtOffset(margin, y);
                contentStream.showText("Transactions:");
                contentStream.endText();

                y -= 20;
                for (Transaction tx : statement.getTransactions()) {
                    contentStream.beginText();
                    contentStream.newLineAtOffset(margin, y);
                    String line = String.format(
                            "%s | %s -> %s | %s %s | %s",
                            tx.getOccurredAt(),
                            tx.getFromAccountId(),
                            tx.getToAccountId(),
                            tx.getSourceAmount() != null ? tx.getSourceAmount().getAmount() : "",
                            tx.getSourceAmount() != null ? tx.getSourceAmount().getCurrency() : "",
                            tx.getType()
                    );
                    contentStream.showText(line);
                    contentStream.endText();
                    y -= 15;
                    if (y < margin) {
                        break;
                    }
                }
            }

            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            document.save(baos);
            return baos.toByteArray();
        } catch (IOException e) {
            throw new IllegalStateException("Failed to generate PDF", e);
        }
    }
}
