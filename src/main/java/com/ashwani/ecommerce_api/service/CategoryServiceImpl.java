package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.CategoryRequestDto;
import com.ashwani.ecommerce_api.dto.CategoryResponseDto;
import com.ashwani.ecommerce_api.entity.Category;
import com.ashwani.ecommerce_api.exception.ResourceNotFoundException;
import com.ashwani.ecommerce_api.repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl (CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryResponseDto createCategory(CategoryRequestDto request) {
        Category category = new Category();
        category.setName(request.getName());
        Category savedCategory = categoryRepository.save(category);
        return mapToDto(savedCategory);
    }

    @Override
    public CategoryResponseDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Category not found with id " + id
                ));
        return mapToDto(category);
    }

    @Override
    public List<CategoryResponseDto> getAllCategories() {
        List<Category> allCategory= categoryRepository.findAll();
        return allCategory.stream()
                .map(this::mapToDto)
                .toList();
    }

    @Override
    public CategoryResponseDto updateCategory(Long id, CategoryRequestDto request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Category not found with id " + id
                ));
        category.setName(request.getName());
        Category updatedCategory = categoryRepository.save(category);
        return mapToDto(updatedCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Category not found with id " + id
                ));
        categoryRepository.delete(category);
    }

    private CategoryResponseDto mapToDto (Category category) {
        return new CategoryResponseDto(
                category.getId(),
                category.getName()
        );
    }
}
