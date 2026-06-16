package com.example.expensetracker.mapper;

import com.example.expensetracker.dto.expense.ExpenseRequestDTO;
import com.example.expensetracker.dto.expense.ExpenseResponseDTO;
import com.example.expensetracker.entity.Expense;

public class ExpenseMapper {

    // DTO -> Entity
    public static Expense toEntity(ExpenseRequestDTO dto) {

        Expense expense = new Expense();

        expense.setAmount(dto.getAmount());
        expense.setDescription(dto.getDescription());
        expense.setDate(dto.getDate());

        return expense;
    }

    // Entity -> DTO
    public static ExpenseResponseDTO toResponseDTO(Expense expense) {

        ExpenseResponseDTO dto = new ExpenseResponseDTO();

        dto.setId(expense.getId());
        dto.setAmount(expense.getAmount());
        dto.setDescription(expense.getDescription());
        dto.setDate(expense.getDate());

        // Set category name if category exists
        if (expense.getCategory() != null) {
            dto.setCategoryName(
                    expense.getCategory().getName()
            );
        }

        return dto;
    }
}