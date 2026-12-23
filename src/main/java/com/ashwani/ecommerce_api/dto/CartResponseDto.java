package com.ashwani.ecommerce_api.dto;

import java.util.List;

public class CartResponseDto {
    private Long id;
    private Long userId;
    private List<CartItemResponseDto> items;

    public CartResponseDto() {}
    public CartResponseDto(Long id, Long userId) {
        this(id, userId, List.of());
    }
    public CartResponseDto(Long id, Long userId, List<CartItemResponseDto> items) {
        this.id = id;
        this.userId = userId;
        this.items = items;
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public List<CartItemResponseDto> getItems() { return items; }
    public void setItems(List<CartItemResponseDto> items) { this.items = items; }
}
