package com.example.expensetracker.dto.expense;

import java.time.LocalDate;

public class ExpenseResponseDTO {

    private Integer id;
    private Double amount;
    private String description;
    private LocalDate date;
    private String categoryName;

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