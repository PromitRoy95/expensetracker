package com.promit.models;

import java.math.BigDecimal;
import java.sql.Date;

public class Expense {
    private Long id;
    private BigDecimal amount;
    private Date date;
    private String category;
    private Long categoryId;

    public Expense(Long id, BigDecimal amount, Date date, String category) {
        this.id = id;
        this.amount = amount;
        this.date = date;
        this.category = category;
        this.categoryId = 0L;
    }

    public Expense(BigDecimal amount, Date date, Long categoryId) {
        this.id = 0L;
        this.amount = amount;
        this.date = date;
        this.category = "";
        this.categoryId = categoryId;
    }

    public Expense() {

    }

    public Long getId() {
        return this.id;
    }

    public BigDecimal getAmount() {
        return this.amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Date getDate() {
        return this.date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getCategory() {
        return this.category;
    }

    public Long getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }
}
