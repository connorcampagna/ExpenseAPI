package com.connorcampagna.ExpenseAPI.controller;

import com.connorcampagna.ExpenseAPI.entity.Expense;
import com.connorcampagna.ExpenseAPI.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")

public class ExpenseController {
    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    public Expense addExpense(@RequestBody Expense expense) {
        return expenseService.logExpense(expense);
    }

    @GetMapping
    public List<Expense> getAllExpenses() {
        return expenseService.findAll();
    }
}
