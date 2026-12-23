package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.ProductRequestDto;
import com.ashwani.ecommerce_api.dto.ProductResponseDto;

import java.util.List;

public interface ProductService {
    ProductResponseDto createProduct(ProductRequestDto request);
    ProductResponseDto getProductById(Long id);
    List<ProductResponseDto> getAllProducts();
    ProductResponseDto updateProduct(Long id, ProductRequestDto request);
    void deleteProduct(Long id);
}
