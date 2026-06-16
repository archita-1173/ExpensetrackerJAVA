package com.example.expensetracker.controller;

import com.example.expensetracker.dto.category.CategoryRequestDTO;
import com.example.expensetracker.dto.category.CategoryResponseDTO;
import com.example.expensetracker.service.CategoryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping
    public CategoryResponseDTO addCategory(
            @RequestBody CategoryRequestDTO requestDTO) {

        return categoryService.saveCategory(requestDTO);
    }

    @GetMapping
    public List<CategoryResponseDTO> getAllCategories() {

        return categoryService.getAllCategories();
    }

}