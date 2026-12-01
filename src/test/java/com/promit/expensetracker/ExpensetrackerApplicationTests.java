package com.promit.expensetracker;

import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
//import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;

import com.mysql.cj.jdbc.MysqlDataSource;

class ExpensetrackerApplicationTests {


	@Test
	void contextLoads() {
	}

	@Test 
	void testJdbcTemplate() {
		MysqlDataSource dataSource = new MysqlDataSource();
		dataSource.setUrl("jdbc:mysql://localhost:3306/mydb");
		dataSource.setUser("testuser");
		dataSource.setPassword("testuserpassword");

		JdbcTemplate jdbcTemplate =
			new JdbcTemplate(dataSource);

		List<Map<String, Object>> rows =
    		jdbcTemplate.queryForList("SELECT * FROM USERS");

		for(Map<String, Object> row: rows) {
			System.out.println(row.get("ID"));
			System.out.println(row.get("NAME"));
		}

		
	}
}

