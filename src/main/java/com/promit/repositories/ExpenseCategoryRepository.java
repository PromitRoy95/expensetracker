package com.promit.repositories;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.promit.models.ExpenseCategory;

@Repository 
public class ExpenseCategoryRepository {
    private final JdbcTemplate jdbcTemplate;
    
    public ExpenseCategoryRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<ExpenseCategory> getExpenseCategories() {
        String sql = "SELECT CATEGORY_ID, CATEGORY_NAME FROM mydb.EXPENSE_CATEGORY";
        return jdbcTemplate.query(sql, (rs, rowNum) -> 
        new ExpenseCategory(
            rs.getLong("CATEGORY_ID"), 
            rs.getString("CATEGORY_NAME")
        ));
    }
}
