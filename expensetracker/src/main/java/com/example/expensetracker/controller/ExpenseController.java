package com.example.expensetracker.controller;

import com.example.expensetracker.dto.expense.ExpenseRequestDTO;
import com.example.expensetracker.dto.expense.ExpenseResponseDTO;
import com.example.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    // Create Expense
    @PostMapping
    public ExpenseResponseDTO addExpense(
            @Valid @RequestBody ExpenseRequestDTO requestDTO) {

        return expenseService.saveExpense(requestDTO);
    }

    // Get All Expenses
    @GetMapping
    public List<ExpenseResponseDTO> getAllExpenses() {

        return expenseService.getAllExpenses();
    }

    // Get Expense By Id
    @GetMapping("/{id}")
    public Optional<ExpenseResponseDTO> getExpenseById(
            @PathVariable Integer id) {

        return Optional.ofNullable(expenseService.getExpenseById(id));
    }

    // Delete Expense
    @DeleteMapping("/{id}")
    public void deleteExpense(
            @PathVariable Integer id) {

        expenseService.deleteExpense(id);
    }
}