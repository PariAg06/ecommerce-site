package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.CartResponseDto;

public interface CartService {
    CartResponseDto getCartByUserId(Long userId);

    CartResponseDto addProductToCart(
            Long userId,
            Long productId,
            Integer quantity
    );

    CartResponseDto updateCartItemQuantity(
            Long userId,
            Long productId,
            Integer quantity
    );

    CartResponseDto removeProductFromCart(
            Long userId,
            Long productId
    );

    void clearCart(Long userId);
}
