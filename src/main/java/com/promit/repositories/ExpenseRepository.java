package com.promit.repositories;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.promit.models.Expense;
import com.promit.models.ExpenseCategory;

@Repository 
public class ExpenseRepository {
    private final JdbcTemplate jdbcTemplate;
    
    public ExpenseRepository(JdbcTemplate jdbcTemplate){
        this.jdbcTemplate = jdbcTemplate;
    }
    
    public List<Expense> findAll() {
        String sql = "SELECT " +
                        "  e.EXPENSE_ID, " + 
                        "  e.EXPENSE_AMOUNT, " +
                        "  e.EXPENSE_DATE, " +
                        "  c.CATEGORY_NAME " +
                        "FROM mydb.EXPENSES e " +
                        "JOIN mydb.EXPENSE_CATEGORY c ON e.CATEGORY_ID = c.CATEGORY_ID " +
                        "ORDER BY e.EXPENSE_DATE ";

        return jdbcTemplate.query(sql, (rs, rowNum) -> 
        new Expense(
            rs.getLong("EXPENSE_ID"),
            rs.getBigDecimal("EXPENSE_AMOUNT"),
            rs.getDate("EXPENSE_DATE"),
            rs.getString("CATEGORY_NAME")
            ));
    }

    public List<Expense> getExpensePage(Long page) {
        String sql = "SELECT " +
                        "  e.EXPENSE_ID, " + 
                        "  e.EXPENSE_AMOUNT, " +
                        "  e.EXPENSE_DATE, " +
                        "  c.CATEGORY_NAME " +
                        "FROM mydb.EXPENSES e " +
                        "JOIN mydb.EXPENSE_CATEGORY c ON e.CATEGORY_ID = c.CATEGORY_ID " +
                        "ORDER BY e.EXPENSE_DATE LIMIT 8 OFFSET " + (page-1);

        return jdbcTemplate.query(sql, (rs, rowNum) -> 
        new Expense(
            rs.getLong("EXPENSE_ID"),
            rs.getBigDecimal("EXPENSE_AMOUNT"),
            rs.getDate("EXPENSE_DATE"),
            rs.getString("CATEGORY_NAME")
            ));
    }

    // date in the format 2026-01-01
    public int save(BigDecimal amount, Date date, Long category_id) {
        String sql = "INSERT INTO mydb.EXPENSES(EXPENSE_AMOUNT,EXPENSE_DATE,CATEGORY_ID) VALUES (?,?,?)";
        return jdbcTemplate.update(sql, amount, date, category_id);
    }
}
