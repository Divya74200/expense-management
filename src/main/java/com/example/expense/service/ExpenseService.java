package com.example.expense.service;

import com.example.expense.model.Expense;
import com.example.expense.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public Expense addExpense(Expense expense) {
        return repository.save(expense);
    }

    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    public Expense updateExpense(Long id, Expense expense) {
        Expense existingExpense = repository.findById(id).orElseThrow();
        existingExpense.setAmount(expense.getAmount());
        existingExpense.setDescription(expense.getDescription());
        return repository.save(existingExpense);
    }

    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}
