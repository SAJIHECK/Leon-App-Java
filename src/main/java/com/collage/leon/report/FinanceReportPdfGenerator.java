package com.collage.leon.report;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.stereotype.Component;

import com.collage.leon.domain.FinanceTransaction;
import com.collage.leon.enums.TransactionType;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

@Component
public class FinanceReportPdfGenerator {

    public byte[] generate(List<FinanceTransaction> transactions) {

        try {
            Document document = new Document(PageSize.A4, 36, 36, 120, 36);
            ByteArrayOutputStream out = new ByteArrayOutputStream();

            PdfWriter writer = PdfWriter.getInstance(document, out);
            writer.setPageEvent(new LetterHeadPageEvent()); // your letterhead

            document.open();

            addTitle(document);
            addTable(document, transactions);

            document.close();
            return out.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error generating Finance PDF", e);
        }
    }

    private void addTitle(Document document) throws Exception {

        Font titleFont = new Font(Font.HELVETICA, 14, Font.BOLD);
        Paragraph title = new Paragraph("Finance Transaction Report", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        title.setSpacingAfter(10);
        document.add(title);
    }

    private void addTable(Document document, List<FinanceTransaction> list) throws Exception {

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        table.setSpacingBefore(10);
        table.setWidths(new float[]{2, 3, 3, 2, 2, 4, 2});

        table.setHeaderRows(1); // 👈 header repeats on every page
        addTableHeader(table);
        double totalAmount = addTableData(table, list);
        addTotalRow(table, totalAmount);

        document.add(table); // auto page break handled by iText
    }

    private void addTableHeader(PdfPTable table) {

        Font headFont = new Font(Font.HELVETICA, 9, Font.BOLD);

        Stream.of(
                "Date",
                "Program",
                "Category",
                "Type",
                "Payment Mode",
                "Collected From / Paid To",
                "Amount"
        ).forEach(title -> {
            PdfPCell header = new PdfPCell(new Phrase(title, headFont));
            header.setHorizontalAlignment(Element.ALIGN_CENTER);
            header.setBackgroundColor(Color.LIGHT_GRAY);
            header.setPadding(6);
            table.addCell(header);
        });
    }

    private double addTableData(PdfPTable table, List<FinanceTransaction> list) {

        Font font = new Font(Font.HELVETICA, 9);
        double total = 0;

        for (FinanceTransaction ft : list) {

            double signedAmount =
                    ft.getTransactionType() == TransactionType.INCOME
                            ? ft.getAmount()
                            : -ft.getAmount();

            total += signedAmount;

            table.addCell(new PdfPCell(
                    new Phrase(ft.getTransactionDate().toString(), font)));

            table.addCell(new PdfPCell(
                    new Phrase(ft.getProgram().getProgramName(), font)));

            table.addCell(new PdfPCell(
                    new Phrase(ft.getCategory().getCategoryName(), font)));

            table.addCell(new PdfPCell(
                    new Phrase(ft.getTransactionType().name(), font)));

            table.addCell(new PdfPCell(
                    new Phrase(ft.getPaymentMode().name(), font)));

            String party = ft.getTransactionType() == TransactionType.INCOME
                    ? ft.getCollectedFrom()
                    : ft.getPaidTo();

            table.addCell(new PdfPCell(
                    new Phrase(party != null ? party : "-", font)));

            PdfPCell amountCell = new PdfPCell(
                    new Phrase(String.format("%.2f", signedAmount), font));
            amountCell.setHorizontalAlignment(Element.ALIGN_RIGHT);
            table.addCell(amountCell);
        }

        return total;
    }

    private void addTotalRow(PdfPTable table, double totalAmount) {

        Font totalFont = new Font(Font.HELVETICA, 10, Font.BOLD);

        PdfPCell totalLabel = new PdfPCell(new Phrase("TOTAL", totalFont));
        totalLabel.setColspan(6);
        totalLabel.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totalLabel.setPadding(8);
        totalLabel.setBackgroundColor(Color.LIGHT_GRAY);

        PdfPCell totalValue = new PdfPCell(
                new Phrase(String.format("%.2f", totalAmount), totalFont));
        totalValue.setHorizontalAlignment(Element.ALIGN_RIGHT);
        totalValue.setPadding(8);
        totalValue.setBackgroundColor(Color.LIGHT_GRAY);

        table.addCell(totalLabel);
        table.addCell(totalValue);
    }
}
