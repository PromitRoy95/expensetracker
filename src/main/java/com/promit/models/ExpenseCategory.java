package com.promit.models;

public class ExpenseCategory {
    private Long categoryId;
    private String categoryName;
    public ExpenseCategory(Long categoryId, String categoryName) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
    }

    public Long getCategoryId() {
        return this.categoryId;
    } 

    public String getCategoryName() {
        return this.categoryName;
    }
}
