package com.promit.expensetracker;

import java.util.List;

import org.springframework.http.ResponseEntity;

//import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promit.models.Expense;
import com.promit.models.ExpenseCategory;
import com.promit.services.ExpenseCategoryService;
import com.promit.services.ExpenseService;

//import com.promit.entities.Expense;

@RestController 
@Controller 
public class ExpenseRestController {

    private final ExpenseService service;
    private final ExpenseCategoryService expenseCategoryService;
    
    public ExpenseRestController(ExpenseService service, ExpenseCategoryService expenseCategoryService) {
        this.service = service;
        this.expenseCategoryService = expenseCategoryService;
    }

    @RequestMapping("/api/expenses/{page}")
    public List<Expense> getExpensePage(@PathVariable Long page) {
        return service.getExpensePage(page);
    }

    @PostMapping ("/api/expenses/create")
    public ResponseEntity<String> saveExpense(@RequestBody Expense expense) {
        System.out.println(expense.getAmount());
        System.out.println(expense.getDate());
        System.out.println(expense.getCategoryId());
        service.saveExpense(expense.getAmount(), expense.getDate(), expense.getCategoryId());
        return ResponseEntity.ok("Expense saved");
    }

    @RequestMapping ("api/categories")
    public List<ExpenseCategory> getExpenseCategories() {
        return expenseCategoryService.getExpenseCategories();
    }
}
