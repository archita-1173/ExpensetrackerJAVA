package com.example.expensetracker.dto.expense;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Positive;

import java.time.LocalDate;

public class ExpenseRequestDTO {

    @Positive
    private Double amount;

    @NotBlank
    private String description;

    @PastOrPresent
    private LocalDate date;

    private Integer categoryId;
    private Integer userId;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public ExpenseRequestDTO(Double amount, LocalDate date, Integer userId, String description, Integer categoryId) {
        this.amount = amount;
        this.date = date;
        this.userId = userId;
        this.description = description;
        this.categoryId = categoryId;
    }

    public ExpenseRequestDTO() {
    }

    public ExpenseRequestDTO(Double amount,
                             String description,
                             LocalDate date,
                             Integer categoryId) {
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.categoryId = categoryId;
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

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }
}