package com.promit.expensetracker;

import java.math.BigDecimal;
import java.util.List;

//import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.promit.models.Expense;
import com.promit.services.ExpenseService;

//import com.promit.entities.Expense;

@RestController 
@Controller 
public class ExpenseRestController {

    private final ExpenseService service;
    
    public ExpenseRestController(ExpenseService service) {
        this.service = service;
    }

    @RequestMapping("/api/expenses/{page}")
    public List<Expense> getExpensePage(@PathVariable Long page) {
        return service.getExpensePage(page);
    }
}
