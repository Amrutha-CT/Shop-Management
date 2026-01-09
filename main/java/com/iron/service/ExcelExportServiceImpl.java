package com.iron.service;

import java.io.IOException;
import java.util.List;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iron.entity.Expense;
import com.iron.entity.Order;
import com.iron.repository.ExpenseRepository;
import com.iron.repository.OrderRepository;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class ExcelExportServiceImpl implements ExcelExportService {

	@Autowired
	private OrderRepository orderRepository;

	@Autowired
	private ExpenseRepository expenseRepository;

	@Override
	public void exportToExcel(HttpServletResponse response) throws IOException {
		List<Order> orders = orderRepository.findAll();
		List<Expense> expenses = expenseRepository.findAll();

		try (Workbook workbook = new XSSFWorkbook()) {
			// --- TAB 1: ORDERS ---
			Sheet orderSheet = workbook.createSheet("Orders");
			Row header = orderSheet.createRow(0);
			String[] orderHeaders = { "Customer Name", "Phone", "Amount (₹)", "Work Status", "Payment Status" };
			for (int i = 0; i < orderHeaders.length; i++) {
				header.createCell(i).setCellValue(orderHeaders[i]);
			}

			int rowNum = 1;
			for (Order order : orders) {
				Row row = orderSheet.createRow(rowNum++);
				row.createCell(0).setCellValue(order.getCustomerName());
				row.createCell(1).setCellValue(order.getCustomerPhone());
				row.createCell(2).setCellValue(order.getTotalAmount());
				row.createCell(3).setCellValue(order.getWorkStatus());
				row.createCell(4).setCellValue(order.getPaymentStatus());
			}

			// --- TAB 2: EXPENSES ---
			Sheet expenseSheet = workbook.createSheet("Expenses");
			Row exHeader = expenseSheet.createRow(0);
			String[] exHeaders = { "Date", "Category", "Description", "Amount (₹)" };
			for (int i = 0; i < exHeaders.length; i++) {
				exHeader.createCell(i).setCellValue(exHeaders[i]);
			}

			int exRowNum = 1;
			for (Expense ex : expenses) {
				Row row = expenseSheet.createRow(exRowNum++);
				row.createCell(0).setCellValue(ex.getDate() != null ? ex.getDate().toString() : "");
				row.createCell(1).setCellValue(ex.getCategory());
				row.createCell(2).setCellValue(ex.getDescription());
				row.createCell(3).setCellValue(ex.getAmount());
			}

			// Write the workbook to the response stream
			workbook.write(response.getOutputStream());
		}
	}
}