package com.iron.service;

import com.iron.entity.Expense;
import java.util.List;

public interface ExpenseService {
    List<Expense> getAllExpenses();
    List<Expense> getGeneralExpenses();
    void saveExpense(Expense expense, String formType, String role);
    Expense getExpenseById(Long id);
    void deleteExpense(Long id);
}