package com.expensetracker.app.service;

import com.expensetracker.app.model.Expense;
import com.expensetracker.app.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    // Create
    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    // Get All
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // Get by ID
    public Expense getExpenseById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Expense not found"));
    }

    // Update
    public Expense updateExpense(Long id, Expense updatedExpense) {
        Expense expense = getExpenseById(id);

        expense.setTitle(updatedExpense.getTitle());
        expense.setAmount(updatedExpense.getAmount());
        expense.setCategory(updatedExpense.getCategory());
        expense.setDate(updatedExpense.getDate());

        return repository.save(expense);
    }

    // Delete
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}