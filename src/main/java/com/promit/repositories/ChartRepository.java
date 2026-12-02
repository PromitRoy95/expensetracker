package com.promit.repositories;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.promit.models.BarChartData;

@Repository 
public class ChartRepository {
    private final JdbcTemplate jdbcTemplate;
    public ChartRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
    public List<BarChartData> getBarData() {
        String sql = "SELECT " +
            "DATE_FORMAT(EXPENSE_DATE, '%Y-%m') AS month, " +
            " SUM(EXPENSE_AMOUNT) AS total_expense" + 
            " FROM mydb.EXPENSES " +
            " WHERE mydb.EXPENSES.EXPENSE_DATE >= DATE_SUB(CURDATE(), INTERVAL 6 MONTH)" +
            " GROUP BY DATE_FORMAT(EXPENSE_DATE, '%Y-%m') " +
            " ORDER BY month;";

        return jdbcTemplate.query(sql, (rs, rowNum) -> 
            new BarChartData(rs.getString("MONTH"), rs.getLong("TOTAL_EXPENSE"))
        );
    }

    public List<BarChartData> getPieData() {
        String sql = "SELECT " + 
                "    c.CATEGORY_ID, " +
                "    c.CATEGORY_NAME, " +
                "    SUM(e.EXPENSE_AMOUNT) AS TOTAL_EXPENSE " +
                " FROM mydb.EXPENSE_CATEGORY c " +
                " JOIN mydb.EXPENSES e ON c.CATEGORY_ID = e.CATEGORY_ID" +
                " GROUP BY c.CATEGORY_ID;";
        return jdbcTemplate.query(sql, (rs, rowNum) -> 
            new BarChartData(rs.getString("CATEGORY_NAME"), rs.getLong("TOTAL_EXPENSE"))
        );
    }
}
