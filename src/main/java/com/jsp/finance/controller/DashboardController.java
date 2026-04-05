package com.jsp.finance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.finance.service.FinancialRecordService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

	@Autowired
	private FinancialRecordService financialRecordService;

	@GetMapping("/summary")
	public ResponseEntity<?> getDashboardSummary() {
		return financialRecordService.getDashboardSummary();
	}

	@GetMapping("/recent-activity")
	public ResponseEntity<?> getRecentActivity() {
		return financialRecordService.getRecentActivity();
	}

	@GetMapping("/category-summary")
	public ResponseEntity<?> getCategorySummary() {
		return financialRecordService.getCategorySummary();
	}
}
