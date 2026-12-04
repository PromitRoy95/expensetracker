package com.promit.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.promit.models.ExpenseCategory;
import com.promit.repositories.ExpenseCategoryRepository;

@Service 
public class ExpenseCategoryService {
    private final ExpenseCategoryRepository repository;

    public ExpenseCategoryService(ExpenseCategoryRepository repository) {
        this.repository = repository;
    }

    public List<ExpenseCategory> getExpenseCategories() {
        return repository.getExpenseCategories();
    }
}
