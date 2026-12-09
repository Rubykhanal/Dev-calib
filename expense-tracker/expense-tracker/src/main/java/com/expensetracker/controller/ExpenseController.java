package com.expensetracker.controller;

import com.expensetracker.model.Expense;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExpenseController {

    @GetMapping("/expenses/hello")
    public String hello() {
        return "Welcome to Expense Tracker";
    }

    @GetMapping("/expenses/sample")
    public Expense getExpense() {
        Expense expense = new Expense(1, "Groceries", "Food", 50.00);
        return expense;
    }
}