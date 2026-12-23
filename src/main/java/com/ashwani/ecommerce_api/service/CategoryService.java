package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.CategoryRequestDto;
import com.ashwani.ecommerce_api.dto.CategoryResponseDto;

import java.util.List;

public interface CategoryService {
    CategoryResponseDto createCategory(CategoryRequestDto request);
    CategoryResponseDto getCategoryById(Long id);
    List<CategoryResponseDto> getAllCategories();
    CategoryResponseDto updateCategory(Long id, CategoryRequestDto request);
    void deleteCategory(Long id);
}
