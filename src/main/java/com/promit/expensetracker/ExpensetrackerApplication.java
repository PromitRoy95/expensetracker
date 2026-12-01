package com.promit.expensetracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Move everything to same package
@SpringBootApplication(scanBasePackages = "com.promit")
public class ExpensetrackerApplication {
	public static void main(String[] args) {
		SpringApplication.run(ExpensetrackerApplication.class, args);
	}
}
