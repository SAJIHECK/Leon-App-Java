package com.collage.leon.services;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.collage.leon.dao.FinanceTransactionDao;
import com.collage.leon.domain.FinanceTransaction;
import com.collage.leon.enums.PaymentMode;


@Service
public class FinanceTransactionService {

    @Autowired
    private FinanceTransactionDao transactionDao;

    public FinanceTransaction createTransaction(FinanceTransaction transaction) {
       // transaction.setTransactionDate(LocalDate.now());
        transaction.setActive(true);
        return transactionDao.save(transaction);
    }

    public Double getCashBalance() {
        return transactionDao.getBalanceByPaymentMode(PaymentMode.CASH);
    }

    public Double getUpiBalance() {
        return transactionDao.getBalanceByPaymentMode(PaymentMode.UPI);
    }

    public Double getBankBalance() {
        return transactionDao.getBalanceByPaymentMode(PaymentMode.BANK);
    }

    public Double getProgramBalance(Long programId) {
        return transactionDao.getProgramBalance(programId);
    }
    
    public List<FinanceTransaction> getTransactions(
            Long programId, Long categoryId,Long recent) {

        // Case 1: NO filter → recent 5 only
        if (programId == null && categoryId == null&& recent!=null) {
            return transactionDao.findTransactions(
                    null,
                    null,
                    PageRequest.of(0, 5)
            );
        }

        // Case 2: Any filter present → return ALL
        return transactionDao.findTransactions(
                programId,
                categoryId,
                Pageable.unpaged()
        );
    }
    
    public Map<String, Double> getBalance(Long programId, Long categoryId) {

        Double cash = transactionDao.getBalanceByPaymentMode(
                programId, categoryId, PaymentMode.CASH);

        Double upi = transactionDao.getBalanceByPaymentMode(
                programId, categoryId, PaymentMode.UPI);

        Double bank = transactionDao.getBalanceByPaymentMode(
                programId, categoryId, PaymentMode.BANK);

        Map<String, Double> balance = new HashMap<>();
        balance.put("cash", cash);
        balance.put("upi", upi);
        balance.put("bank", bank);
        balance.put("total", cash + upi + bank);

        return balance;
    }
    
    public FinanceTransaction getFinanceTransactionById(Long id) {
        return transactionDao.findById(id)
                .orElseThrow(() -> new RuntimeException("Program not found with id: " + id));
    }

    // SOFT DELETE (active = false)
    public void deleteFinanceTransaction(Long id) {
    	FinanceTransaction financeTransaction = getFinanceTransactionById(id);
    	financeTransaction.setActive(false);
    	transactionDao.save(financeTransaction);
    }

}
