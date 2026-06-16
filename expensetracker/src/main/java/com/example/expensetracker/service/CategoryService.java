package com.example.expensetracker.service;

import com.example.expensetracker.dto.category.CategoryRequestDTO;
import com.example.expensetracker.dto.category.CategoryResponseDTO;
import com.example.expensetracker.entity.Category;
import com.example.expensetracker.mapper.CategoryMapper;
import com.example.expensetracker.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public CategoryResponseDTO saveCategory(CategoryRequestDTO requestDTO) {

        Category category = CategoryMapper.toEntity(requestDTO);

        Category savedCategory = categoryRepository.save(category);

        return CategoryMapper.toResponseDTO(savedCategory);
    }

    public List<CategoryResponseDTO> getAllCategories() {

        return categoryRepository.findAll()
                .stream()
                .map(CategoryMapper::toResponseDTO)
                .toList();
    }

}