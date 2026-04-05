package com.jsp.finance.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.finance.entity.FinancialRecord;
import com.jsp.finance.util.RecordType;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Integer> {

	List<FinancialRecord> findByType(RecordType type);

	List<FinancialRecord> findByCategory(String category);

	List<FinancialRecord> findByDateBetween(LocalDate startDate, LocalDate endDate);

	List<FinancialRecord> findByTypeAndCategory(RecordType type, String category);

//	Object updateRecord(int id, FinancialRecord record);

}
