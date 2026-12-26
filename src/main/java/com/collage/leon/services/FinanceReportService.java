package com.collage.leon.services;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.collage.leon.dao.FinanceTransactionDao;
import com.collage.leon.domain.FinanceTransaction;
import com.collage.leon.report.FinanceReportPdfGenerator;
@Service
public class FinanceReportService {
	@Autowired
	private FinanceTransactionDao dao;

	@Autowired
	private FinanceReportPdfGenerator pdfGenerator;

	public byte[] downloadReport(Long programId, Long categoryId, LocalDate fromDate, LocalDate toDate) {

		List<FinanceTransaction> data = dao.findTransactions(programId, categoryId, Pageable.unpaged());
		return pdfGenerator.generate(data);
	}
}
