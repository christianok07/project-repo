package com.example.expensetracker;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExpenseRepo extends JpaRepository<Expense, Long> {
    List<Expense> findByUserId(Long userId);                // Expenses by user
}
