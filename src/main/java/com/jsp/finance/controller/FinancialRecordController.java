package com.jsp.finance.controller;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.finance.entity.FinancialRecord;
import com.jsp.finance.service.FinancialRecordService;
import com.jsp.finance.util.RecordType;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/records")
public class FinancialRecordController {

	@Autowired
	private FinancialRecordService financialRecordService;

	@PostMapping
	public ResponseEntity<?> saveRecord(@Valid @RequestBody FinancialRecord record) {

		return financialRecordService.saveRecord(record);
	}

	@GetMapping
	public ResponseEntity<?> getAllRecords() {
		return financialRecordService.getAllRecords();
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getRecordById(@PathVariable int id) {
		return financialRecordService.getRecordById(id);
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateRecord(@PathVariable int id, @RequestBody FinancialRecord record) {

		return financialRecordService.updateRecord(id, record);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteRecord(@PathVariable int id) {
		return financialRecordService.deleteRecord(id);
	}

	@GetMapping("/type/{type}")
	public ResponseEntity<?> getRecordsByType(@PathVariable RecordType type) {

		return financialRecordService.getRecordsByType(type);
	}

	@GetMapping("/category/{category}")
	public ResponseEntity<?> getRecordsByCategory(@PathVariable String category) {

		return financialRecordService.getRecordsByCategory(category);
	}

	@GetMapping("/date-range")
	public ResponseEntity<?> getRecordsByDateRange(
			@RequestParam @DateTimeFormat(pattern = "dd-mm=yyyy") LocalDate startDate,
			@RequestParam @DateTimeFormat(pattern = "dd-mm-yyy") LocalDate endDate) {

		return financialRecordService.getRecordByDateRange(startDate, endDate);
	}

	@GetMapping("/type/{type}/category/{category}")
	public ResponseEntity<?> getRecordsByTypeAndCategory(@PathVariable RecordType type, @PathVariable String category) {

		return financialRecordService.getRecordsByTypeAndCategory(type, category);
	}
}
