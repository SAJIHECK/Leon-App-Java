package com.collage.leon.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.collage.leon.domain.FinanceTransaction;
import com.collage.leon.services.FinanceReportService;
import com.collage.leon.services.FinanceTransactionService;

@RestController
@RequestMapping("/finance")
@CrossOrigin(origins = "http://localhost:4200")
public class FinanceTransactionController {

    @Autowired
    private FinanceTransactionService financeService;
    @Autowired
    FinanceReportService financeReportService;

    @PostMapping("/create")
    public ResponseEntity<FinanceTransaction> createTransaction(
            @RequestBody FinanceTransaction transaction) {
        return ResponseEntity.ok(financeService.createTransaction(transaction));
    }

    @GetMapping("/balance")
    public ResponseEntity<Map<String, Double>> getOverallBalance() {
        Map<String, Double> balance = new HashMap<>();
        balance.put("cash", financeService.getCashBalance());
        balance.put("upi", financeService.getUpiBalance());
        balance.put("bank", financeService.getBankBalance());
        balance.put("total",
                financeService.getCashBalance()
              + financeService.getUpiBalance()
              + financeService.getBankBalance());

        return ResponseEntity.ok(balance);
    }

    @GetMapping("/program/{programId}/balance")
    public ResponseEntity<Double> getProgramBalance(@PathVariable Long programId) {
        return ResponseEntity.ok(financeService.getProgramBalance(programId));
    }
    
    @GetMapping("/transactions")
    public ResponseEntity<List<FinanceTransaction>> getTransactions(
            @RequestParam(required = false) Long programId,
            @RequestParam(required = false) Long categoryId,@RequestParam(required = false) Long recent) {

        return ResponseEntity.ok(
                financeService.getTransactions(programId, categoryId,recent)
        );
    }
    
    @GetMapping("/balance/{programId}")
    public ResponseEntity<Map<String, Double>> getBalanceByProgram(
            @PathVariable Long programId) {

        return ResponseEntity.ok(
                financeService.getBalance(programId, null)
        );
    }

    @GetMapping("/balance/{programId}/{categoryId}")
    public ResponseEntity<Map<String, Double>> getBalanceByProgramAndCategory(
            @PathVariable Long programId,
            @PathVariable Long categoryId) {

        return ResponseEntity.ok(
                financeService.getBalance(programId, categoryId)
        );
    }
    
    // SOFT DELETE PROGRAM
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFinanceTransaction(@PathVariable Long id) {
    	financeService.deleteFinanceTransaction(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/report/pdf")
    public ResponseEntity<byte[]> downloadPdf(
            @RequestParam(required = false) Long programId,
            @RequestParam(required = false) Long categoryId) {

        byte[] pdf = financeReportService.downloadReport(programId, categoryId, null, null);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=finance-report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    
}
