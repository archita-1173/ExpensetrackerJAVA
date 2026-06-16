package com.example.expensetracker.service;

import com.example.expensetracker.dto.expense.ExpenseRequestDTO;
import com.example.expensetracker.dto.expense.ExpenseResponseDTO;
import com.example.expensetracker.entity.Category;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.mapper.ExpenseMapper;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;

    public ExpenseService(
            ExpenseRepository expenseRepository,
            CategoryRepository categoryRepository) {

        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
    }

    // Create Expense
    public ExpenseResponseDTO saveExpense(ExpenseRequestDTO requestDTO) {

        // Convert DTO to Entity
        Expense expense = ExpenseMapper.toEntity(requestDTO);

        // Find Category using categoryId
        Category category = categoryRepository
                .findById(requestDTO.getCategoryId())
                .orElseThrow(
                        () -> new RuntimeException("Category not found"));

        // Associate Expense with Category
        expense.setCategory(category);

        // Save Expense
        Expense savedExpense = expenseRepository.save(expense);

        // Convert Entity to Response DTO
        return ExpenseMapper.toResponseDTO(savedExpense);
    }

    // Get All Expenses
    public List<ExpenseResponseDTO> getAllExpenses() {

        List<Expense> expenses = expenseRepository.findAll();

        return expenses.stream()
                .map(ExpenseMapper::toResponseDTO)
                .toList();
    }

    // Get Expense By Id
    public ExpenseResponseDTO getExpenseById(Integer id) {

        Expense expense = expenseRepository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException(
                                "Expense not found with id " + id));

        return ExpenseMapper.toResponseDTO(expense);
    }

    // Delete Expense
    public void deleteExpense(Integer id) {

        expenseRepository.deleteById(id);
    }
}