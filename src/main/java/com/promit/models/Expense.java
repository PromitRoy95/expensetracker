package com.promit.models;

import java.math.BigDecimal;
import java.sql.Date;

public class Expense {
    private Long id;
    private BigDecimal amount;
    private Date date;
    private String category;

    public Expense(Long id, BigDecimal amount, Date date, String category) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }

    public Long getId() {
        return this.id;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public Date getDate() {
        return this.date;
    }

    public String getCategory() {
        return this.category;
    }
}
