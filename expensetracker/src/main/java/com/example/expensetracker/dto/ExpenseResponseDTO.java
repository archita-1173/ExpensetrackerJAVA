package com.example.expensetracker.dto.expense;

import java.time.LocalDate;

public class ExpenseResponseDTO {

    private Integer id;
    private Double amount;
    private String description;
    private LocalDate date;
    private String categoryName;
    private String userName;

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public ExpenseResponseDTO(Double amount, String categoryName, LocalDate date, String description, Integer id, String userName) {
        this.amount = amount;
        this.categoryName = categoryName;
        this.date = date;
        this.description = description;
        this.id = id;
        this.userName = userName;
    }

    public ExpenseResponseDTO() {
    }

    public ExpenseResponseDTO(Integer id,
                              Double amount,
                              String description,
                              LocalDate date,
                              String categoryName) {
        this.id = id;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.categoryName = categoryName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }
}