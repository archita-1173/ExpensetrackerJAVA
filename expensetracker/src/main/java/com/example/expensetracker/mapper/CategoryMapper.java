package com.example.expensetracker.mapper;

import com.example.expensetracker.dto.category.CategoryRequestDTO;
import com.example.expensetracker.dto.category.CategoryResponseDTO;
import com.example.expensetracker.entity.Category;

public class CategoryMapper {

    public static Category toEntity(CategoryRequestDTO dto) {

        Category category = new Category();

        category.setName(dto.getName());

        return category;
    }

    public static CategoryResponseDTO toResponseDTO(Category category) {

        CategoryResponseDTO dto = new CategoryResponseDTO();

        dto.setId(category.getId());
        dto.setName(category.getName());

        return dto;
    }

}