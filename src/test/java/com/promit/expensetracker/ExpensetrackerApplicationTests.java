package com.promit.expensetracker;

import java.util.List;
import java.util.Map;
import java.util.Random;

import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mysql.cj.jdbc.MysqlDataSource;

class ExpensetrackerApplicationTests {
	Random r = new Random();

	@Test
	void contextLoads() {
	}

	public Long generateAmount() {
		return r.nextLong(5000L) + 1000L;
	}

	public String generateDate() {
		return "2026-" + (r.nextInt(11) + 1) + "-" + (r.nextInt(29) + 1+ "");
	}

	public Integer generateCategory() {
		return (r.nextInt(7)+1);
	}

	@Test 
	void testJdbcTemplate() {
		MysqlDataSource dataSource = new MysqlDataSource();
		dataSource.setUrl("jdbc:mysql://localhost:3306/mydb");
		dataSource.setUser("testuser");
		dataSource.setPassword("testuserpassword");

		JdbcTemplate jdbcTemplate =
			new JdbcTemplate(dataSource);

		// categories range from 1-8
		// date format is yyyy-mm-dd
		// INSERT INTO mydb.EXPENSES(EXPENSE_AMOUNT,EXPENSE_DATE,CATEGORY_ID) VALUES (12500.00,'2026-01-01',2)
		String sql = """
        INSERT INTO mydb.EXPENSES(EXPENSE_AMOUNT,EXPENSE_DATE,CATEGORY_ID) VALUES (?,?,?)
        """;

		for(int i=0; i<100; i++) {
			jdbcTemplate.update(sql, generateAmount(), generateDate(), generateCategory());
		}
		
	}
}

