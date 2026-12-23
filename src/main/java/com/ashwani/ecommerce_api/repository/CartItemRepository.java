package com.ashwani.ecommerce_api.repository;

import com.ashwani.ecommerce_api.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);
    void deleteByCartId(Long cartId);
    List<CartItem> findByCartId(Long cartId);
}
