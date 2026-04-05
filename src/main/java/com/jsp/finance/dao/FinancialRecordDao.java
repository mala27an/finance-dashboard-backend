package com.jsp.finance.dao;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.jsp.finance.entity.FinancialRecord;
import com.jsp.finance.repository.FinancialRecordRepository;
import com.jsp.finance.util.RecordType;

import jakarta.validation.Valid;

@Repository
public class FinancialRecordDao {

	@Autowired
	private FinancialRecordRepository financialRecordRepository;

	public FinancialRecord saveRecord(@Valid FinancialRecord record) {

		return financialRecordRepository.save(record);
	}

	public List<FinancialRecord> getAllRecords() {

		return financialRecordRepository.findAll();
	}

	public Optional<FinancialRecord> getRecordById(int id) {

		return financialRecordRepository.findById(id);
	}

//	public Object updateRecord(int id, FinancialRecord record) {
//		// TODO Auto-generated method stub
//		return financialRecordRepository.updateRecord(id, record);
//	}

	public void deleteRecord(int id) {

		financialRecordRepository.deleteById(id);
	}

	public List<FinancialRecord> getRecordsByType(RecordType type) {

		return financialRecordRepository.findByType(type);
	}

	public List<FinancialRecord> getRecordsByCategory(String category) {
		return financialRecordRepository.findByCategory(category);
	}

	public List<FinancialRecord> getRecordsByDateRange(LocalDate startDate, LocalDate endDate) {
		return financialRecordRepository.findByDateBetween(startDate, endDate);
	}

	public List<FinancialRecord> getRecordsByTypeAndCategory(RecordType type, String category) {
		return financialRecordRepository.findByTypeAndCategory(type, category);
	}
}
