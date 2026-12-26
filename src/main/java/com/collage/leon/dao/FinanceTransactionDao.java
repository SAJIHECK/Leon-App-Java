package com.collage.leon.dao;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.collage.leon.domain.FinanceTransaction;
import com.collage.leon.enums.PaymentMode;


public interface FinanceTransactionDao extends JpaRepository<FinanceTransaction, Long> {

    @Query("""
        SELECT COALESCE(SUM(
            CASE 
                WHEN t.transactionType = 'INCOME' THEN t.amount
                ELSE -t.amount
            END
        ), 0)
        FROM FinanceTransaction t
        WHERE t.paymentMode = :paymentMode AND t.active = true
    """)
    Double getBalanceByPaymentMode(PaymentMode paymentMode);

    @Query("""
        SELECT COALESCE(SUM(
            CASE 
                WHEN t.transactionType = 'INCOME' THEN t.amount
                ELSE -t.amount
            END
        ), 0)
        FROM FinanceTransaction t
        WHERE t.program.id = :programId AND t.active = true
    """)
    Double getProgramBalance(Long programId);
    
    @Query("""
    		   SELECT COALESCE(SUM(
    		       CASE 
    		         WHEN ft.transactionType = 'INCOME' THEN ft.amount
    		         ELSE -ft.amount
    		       END
    		   ), 0)
    		   FROM FinanceTransaction ft
    		   WHERE ft.program.id = :programId
    		     AND (:categoryId IS NULL OR ft.category.id = :categoryId)
    		     AND ft.paymentMode = :paymentMode
    		     AND ft.active = true
    		""")
    		Double getBalanceByPaymentMode(
    		        @Param("programId") Long programId,
    		        @Param("categoryId") Long categoryId,
    		        @Param("paymentMode") PaymentMode paymentMode);

    
    @Query("""
            SELECT ft FROM FinanceTransaction ft
            WHERE ft.active = true
              AND (:programId IS NULL OR ft.program.id = :programId)
              AND (:categoryId IS NULL OR ft.category.id = :categoryId)
            ORDER BY ft.transactionDate DESC, ft.id DESC
        """)
        List<FinanceTransaction> findTransactions(
                @Param("programId") Long programId,
                @Param("categoryId") Long categoryId,
                Pageable pageable);
    }
