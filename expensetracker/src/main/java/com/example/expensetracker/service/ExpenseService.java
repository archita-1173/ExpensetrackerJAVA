package com.example.expensetracker.service;

import com.example.expensetracker.dto.expense.ExpenseRequestDTO;
import com.example.expensetracker.dto.expense.ExpenseResponseDTO;
import com.example.expensetracker.entity.Category;
import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.entity.User;
import com.example.expensetracker.mapper.ExpenseMapper;
import com.example.expensetracker.repository.CategoryRepository;
import com.example.expensetracker.repository.ExpenseRepository;
import com.example.expensetracker.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public ExpenseService(
            ExpenseRepository expenseRepository,
            CategoryRepository categoryRepository,
            UserRepository userRepository) {

        this.expenseRepository = expenseRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
    }

    // Create Expense
    public ExpenseResponseDTO saveExpense(ExpenseRequestDTO requestDTO) {

        Expense expense = ExpenseMapper.toEntity(requestDTO);

        Category category = categoryRepository
                .findById(requestDTO.getCategoryId())
                .orElseThrow(
                        () -> new RuntimeException("Category not found"));

        User user = userRepository
                .findById(requestDTO.getUserId())
                .orElseThrow(
                        () -> new RuntimeException("User not found"));

        expense.setCategory(category);

        expense.setUser(user);

        Expense savedExpense = expenseRepository.save(expense);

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