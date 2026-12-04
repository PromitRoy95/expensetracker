package com.promit.services;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import org.springframework.stereotype.Service;
import com.promit.models.Expense;
import com.promit.models.ExpenseCategory;
import com.promit.repositories.ExpenseRepository;

@Service 
public class ExpenseService {
    private final ExpenseRepository repository;
    
    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    public List<Expense> getExpensePage(Long page) {
        return repository.getExpensePage(page);
    }

    public int saveExpense(BigDecimal amount, Date date, Long category_id) {
        return repository.save(amount, date, category_id);
    }
}
