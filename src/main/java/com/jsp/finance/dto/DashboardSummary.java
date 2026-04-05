package com.jsp.finance.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class DashboardSummary {

	private BigDecimal totalIncome;
	private BigDecimal totalExpense;
	private BigDecimal totalBalance;
}
