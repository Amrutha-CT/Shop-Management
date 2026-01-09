package com.iron.service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iron.entity.Expense;
import com.iron.entity.Order;
import com.iron.repository.ExpenseRepository;
import com.iron.repository.OrderRepository;

@Service
public class ReportServiceImpl implements ReportService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ExpenseRepository expenseRepository;

	@Override
	public Map<String, Object> getReportData(String range, String startDate, String endDate) {
		List<Order> orders = orderRepository.findAll();
		List<Expense> expenses = expenseRepository.findAll();
		LocalDate now = LocalDate.now();

		// Business Logic for Filtering
		if ("year".equals(range)) {
			orders = orders.stream()
					.filter(o -> o.getEntryDate() != null && o.getEntryDate().getYear() == now.getYear())
					.collect(Collectors.toList());
		} else if ("month".equals(range)) {
			orders = orders.stream()
					.filter(o -> o.getEntryDate() != null && o.getEntryDate().getMonth() == now.getMonth())
					.collect(Collectors.toList());
		} else if (startDate != null && !startDate.isEmpty() && endDate != null && !endDate.isEmpty()) {
			LocalDate start = LocalDate.parse(startDate);
			LocalDate end = LocalDate.parse(endDate);
			orders = orders.stream().filter(o -> o.getEntryDate() != null && !o.getEntryDate().isBefore(start)
					&& !o.getEntryDate().isAfter(end)).collect(Collectors.toList());
		}

		double totalRevenue = orders.stream().mapToDouble(Order::getTotalAmount).sum();
		double totalExpenses = expenses.stream().mapToDouble(Expense::getAmount).sum();

		Map<String, Object> data = new HashMap<>();
		data.put("totalRevenue", totalRevenue);
		data.put("totalExpenses", totalExpenses);
		data.put("netProfit", totalRevenue - totalExpenses);
		data.put("workCompleted", orders.stream().filter(o -> "Completed".equals(o.getWorkStatus())).count());
		data.put("workPending", orders.stream().filter(o -> "Pending".equals(o.getWorkStatus())).count());
		data.put("payCompleted", orders.stream().filter(o -> "Completed".equals(o.getPaymentStatus())).count());
		data.put("payPending", orders.stream().filter(o -> "Pending".equals(o.getPaymentStatus())).count());

		return data;
	}
}