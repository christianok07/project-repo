package com.example.expensetracker;

import com.example.expensetracker.Expense;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ExpenseService {
    private final ExpenseRepo expenseRepo;

    public ExpenseService(ExpenseRepo expenseRepo) {
        this.expenseRepo = expenseRepo;
    }

    public List<Expense> getAllExpenses() {
        return expenseRepo.findAll();
    }

    public Optional<Expense> getExpenseById(Long id) {
        return expenseRepo.findById(id);
    }

    public Expense saveExpense(Expense expense) {
        return expenseRepo.save(expense);
    }

    public void deleteExpense(Long id) {
        expenseRepo.deleteById(id);
    }

    public List<Expense> getExpensesByUserId(Long userId) {
        return expenseRepo.findByUserId(userId);
    }
}
