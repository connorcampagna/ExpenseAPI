package com.connorcampagna.ExpenseAPI.service;

import com.connorcampagna.ExpenseAPI.entity.Expense;
import com.connorcampagna.ExpenseAPI.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    public Expense logExpense(Expense expense) {
        return repo.save(expense);
    }

    public List<Expense> findAll() {
        return repo.findAll();
    }
}
