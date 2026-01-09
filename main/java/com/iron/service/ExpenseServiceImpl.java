package com.iron.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iron.entity.Expense;
import com.iron.repository.ExpenseRepository;

@Service
public class ExpenseServiceImpl implements ExpenseService {

	@Autowired
	private ExpenseRepository expenseRepository;

	@Override
	public List<Expense> getAllExpenses() {
		return expenseRepository.findAll();
	}

	@Override
	public List<Expense> getGeneralExpenses() {
		return expenseRepository.findByCategory("General");
	}

	@Override
	public void saveExpense(Expense expense, String formType, String role) {
		// Business Logic: Determine Category
		if (expense.getCategory() == null || expense.getCategory().isEmpty()) {
			if ("salaryForm".equals(formType)) {
				expense.setCategory("Salary");
			} else {
				expense.setCategory("General");
			}
		}

		// Logic: Force "General" for Worker roles
		if ("WORKER".equalsIgnoreCase(role)) {
			expense.setCategory("General");
		}

		expenseRepository.save(expense);
	}

	@Override
	public Expense getExpenseById(Long id) {
		return expenseRepository.findById(id).orElse(null);
	}

	@Override
	public void deleteExpense(Long id) {
		expenseRepository.deleteById(id);
	}
}