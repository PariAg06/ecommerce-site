package com.ashwani.ecommerce_api.controller;

import com.ashwani.ecommerce_api.dto.CartResponseDto;
import com.ashwani.ecommerce_api.service.CartService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDto> getCartByUserId(
            @PathVariable Long userId) {

        CartResponseDto response =
                cartService.getCartByUserId(userId);

        return ResponseEntity.ok(response);
    }

    @PostMapping("/{userId}/items")
    public ResponseEntity<CartResponseDto> addProductToCart(
            @PathVariable Long userId,
            @RequestParam Long productId,
            @RequestParam Integer quantity) {

        CartResponseDto response =
                cartService.addProductToCart(
                        userId,
                        productId,
                        quantity
                );

        return ResponseEntity.ok(response);
    }

    @PutMapping("/{userId}/items/{productId}")
    public ResponseEntity<CartResponseDto> updateCartItemQuantity(
            @PathVariable Long userId,
            @PathVariable Long productId,
            @RequestParam Integer quantity) {

        CartResponseDto response =
                cartService.updateCartItemQuantity(
                        userId,
                        productId,
                        quantity
                );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}/items/{productId}")
    public ResponseEntity<CartResponseDto> removeProductFromCart(
            @PathVariable Long userId,
            @PathVariable Long productId) {

        CartResponseDto response =
                cartService.removeProductFromCart(
                        userId,
                        productId
                );

        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{userId}/items")
    public ResponseEntity<Void> clearCart(
            @PathVariable Long userId) {

        cartService.clearCart(userId);

        return ResponseEntity.noContent().build();
    }
}