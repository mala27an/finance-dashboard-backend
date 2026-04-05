package com.jsp.finance.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.jsp.finance.dao.FinancialRecordDao;
import com.jsp.finance.dto.CategorySummary;
import com.jsp.finance.dto.DashboardSummary;
import com.jsp.finance.entity.FinancialRecord;
import com.jsp.finance.exception.IdNotFoundException;
import com.jsp.finance.responsestructure.ResponseStructure;
import com.jsp.finance.util.RecordType;

import jakarta.validation.Valid;

@Service
public class FinancialRecordService {

	@Autowired
	private FinancialRecordDao financialRecordDao;

	public ResponseEntity<?> saveRecord(@Valid FinancialRecord record) {

		FinancialRecord savedReord = financialRecordDao.saveRecord(record);

		return ResponseEntity.status(HttpStatus.CREATED).body(ResponseStructure.builder()
				.status(HttpStatus.CREATED.value()).message("Record Created Successfully").body(savedReord).build());
	}

	public ResponseEntity<?> getAllRecords() {
		List<FinancialRecord> records = financialRecordDao.getAllRecords();
		return ResponseEntity.status(HttpStatus.FOUND).body(ResponseStructure.builder().status(HttpStatus.FOUND.value())
				.message("Records Found successfully").body(records).build());
	}

	public ResponseEntity<?> getRecordById(int id) {

		Optional<FinancialRecord> optional = financialRecordDao.getRecordById(id);

		if (optional.isPresent()) {
			return ResponseEntity.status(HttpStatus.FOUND)
					.body(ResponseStructure.builder().status(HttpStatus.FOUND.value())
							.message("Record found successfully by ID").body(optional).build());
		} else {
			throw new IdNotFoundException("Finacial Record Id Not Found");
		}
	}

	public ResponseEntity<?> updateRecord(int id, FinancialRecord record) {
		Optional<FinancialRecord> optional = financialRecordDao.getRecordById(id);

		if (optional.isPresent()) {
			FinancialRecord existingRecord = optional.get();

			existingRecord.setAmount(record.getAmount());
			existingRecord.setType(record.getType());
			existingRecord.setCategory(record.getCategory());
			existingRecord.setDate(record.getDate());
			existingRecord.setDescription(record.getDescription());

			FinancialRecord updatedRecord = financialRecordDao.saveRecord(existingRecord);

			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
					.message("UpdateSuccessfully").body(updatedRecord).build());
		} else {
			throw new IdNotFoundException("Financial Record Id Not Found");
		}

	}

	public ResponseEntity<?> deleteRecord(int id) {
		Optional<FinancialRecord> optional = financialRecordDao.getRecordById(id);

		if (optional.isPresent()) {
			financialRecordDao.deleteRecord(id);

			return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
					.message("Financial Record Deleted Successfully").body(optional).build());
		} else {
			throw new IdNotFoundException("Finacial Id Not Found");
		}
	}

	public ResponseEntity<?> getRecordsByType(RecordType type) {

		List<FinancialRecord> records = financialRecordDao.getRecordsByType(type);

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Records fetched by TYPE successfully").body(records).build());
	}

	public ResponseEntity<?> getRecordsByCategory(String category) {

		List<FinancialRecord> records = financialRecordDao.getRecordsByCategory(category);

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Records fetched by category Successfully").body(records).build());
	}

	public ResponseEntity<?> getRecordByDateRange(LocalDate startDate, LocalDate endDate) {
		List<FinancialRecord> records = financialRecordDao.getRecordsByDateRange(startDate, endDate);

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Records fetched by date and range Successfully").body(records).build());
	}

	public ResponseEntity<?> getRecordsByTypeAndCategory(RecordType type, String category) {
		List<FinancialRecord> records = financialRecordDao.getRecordsByTypeAndCategory(type, category);

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Records fetched by type and category  Successfully").body(records).build());
	}

	// .............Dashbosrrecords................//

	public ResponseEntity<?> getDashboardSummary() {
		List<FinancialRecord> records = financialRecordDao.getAllRecords();

		BigDecimal totalIncome = BigDecimal.ZERO;
		BigDecimal totalExpense = BigDecimal.ZERO;

		for (FinancialRecord record : records) {
			if (record.getType() == RecordType.INCOME) {
				totalIncome = totalIncome.add(record.getAmount());
			} else if (record.getType() == RecordType.EXPENSE) {
				totalExpense = totalExpense.add(record.getAmount());
			}
		}

		DashboardSummary summary = new DashboardSummary();
		summary.setTotalIncome(totalIncome);
		summary.setTotalExpense(totalExpense);
		summary.setTotalBalance(totalIncome.subtract(totalExpense));

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Dashboard summary fetched successfully").body(summary).build());
	}

	public ResponseEntity<?> getRecentActivity() {
		List<FinancialRecord> records = financialRecordDao.getAllRecords();

		records.sort(Comparator.comparing(FinancialRecord::getDate).reversed());

		List<FinancialRecord> recentRecords = new ArrayList<>();

		for (int i = 0; i < records.size() && i < 5; i++) {
			recentRecords.add(records.get(i));
		}
		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Recent activity fetched successfully").body(recentRecords).build());
	}

	public ResponseEntity<?> getCategorySummary() {
		List<FinancialRecord> records = financialRecordDao.getAllRecords();

		Map<String, BigDecimal> categoryMap = new HashMap<>();

		for (FinancialRecord record : records) {
			String category = record.getCategory();

			if (categoryMap.containsKey(category)) {
				categoryMap.put(category, categoryMap.get(category).add(record.getAmount()));
			} else {
				categoryMap.put(category, record.getAmount());
			}
		}

		List<CategorySummary> categorySummaries = new ArrayList<>();

		for (Map.Entry<String, BigDecimal> entry : categoryMap.entrySet()) {
			CategorySummary summary = new CategorySummary();
			summary.setCategory(entry.getKey());
			summary.setTotal(entry.getValue());
			categorySummaries.add(summary);
		}

		return ResponseEntity.status(HttpStatus.OK).body(ResponseStructure.builder().status(HttpStatus.OK.value())
				.message("Category summary fetched successfully").body(categorySummaries).build());
	}

}
