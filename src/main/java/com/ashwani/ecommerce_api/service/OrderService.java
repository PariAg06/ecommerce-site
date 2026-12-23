package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.OrderResponseDto;
import com.ashwani.ecommerce_api.enums.OrderStatus;

import java.util.List;

public interface OrderService {
    OrderResponseDto createOrder(Long userId);
    OrderResponseDto getOrderById(Long orderId);
    List<OrderResponseDto> getOrdersByUserId(Long userId);
    OrderResponseDto updateOrderStatus(
            Long orderId,
            OrderStatus status
    );
    void cancelOrder(Long orderId);
}
