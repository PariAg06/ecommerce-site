package com.ashwani.ecommerce_api.service;

import com.ashwani.ecommerce_api.dto.CartResponseDto;
import com.ashwani.ecommerce_api.dto.CartItemResponseDto;
import com.ashwani.ecommerce_api.entity.Cart;
import com.ashwani.ecommerce_api.entity.CartItem;
import com.ashwani.ecommerce_api.entity.Product;
import com.ashwani.ecommerce_api.entity.User;
import com.ashwani.ecommerce_api.exception.ResourceNotFoundException;
import com.ashwani.ecommerce_api.repository.CartItemRepository;
import com.ashwani.ecommerce_api.repository.CartRepository;
import com.ashwani.ecommerce_api.repository.ProductRepository;
import com.ashwani.ecommerce_api.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class CartServiceImpl implements CartService{

    private final CartRepository cartRepository;
    private final CartItemRepository cartItemRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    public CartServiceImpl(
            CartRepository cartRepository,
            CartItemRepository cartItemRepository,
            ProductRepository productRepository,
            UserRepository userRepository) {
        this.cartRepository = cartRepository;
        this.cartItemRepository = cartItemRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
    }


    @Override
    public CartResponseDto getCartByUserId(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "Cart not found for user with id " + userId
                ));
        return mapToDto (cart);
    }

    @Override
    public CartResponseDto addProductToCart(
            Long userId,
            Long productId,
            Integer quantity) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id " + userId
                ));

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with id " + productId
                ));
        Cart cart = cartRepository.findByUserId(userId)
                .orElseGet(() -> cartRepository.save(new Cart(user)));

        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(cart.getId(), productId)
                .orElse(null);
        if (cartItem != null) {
            cartItem.setQuantity(
                    cartItem.getQuantity() + quantity
            );
        } else {
            cartItem = new CartItem(
                    cart,
                    product,
                    quantity
            );
        }
        cartItemRepository.save(cartItem);
        return mapToDto(cart);
    }

    @Override
    public CartResponseDto updateCartItemQuantity(Long userId, Long productId, Integer quantity) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user with id " + userId
                ));
        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(cart.getId(), productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found in cart"
                ));
        cartItem.setQuantity(quantity);
        cartItemRepository.save(cartItem);
        return mapToDto(cart);
    }

    @Override
    public CartResponseDto removeProductFromCart(Long userId, Long productId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user with id " + userId
                ));
        CartItem cartItem = cartItemRepository
                .findByCartIdAndProductId(cart.getId(), productId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found in cart"
                ));
        cartItemRepository.delete(cartItem);
        return mapToDto(cart);
    }

    @Override
    public void clearCart(Long userId) {
        Cart cart = cartRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Cart not found for user with id " + userId
                ));
        cartItemRepository.deleteByCartId(cart.getId());
    }

    private CartResponseDto mapToDto(Cart cart) {
        var items = cartItemRepository.findByCartId(cart.getId()).stream()
                .map(item -> new CartItemResponseDto(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getQuantity()
                ))
                .toList();
        return new CartResponseDto(cart.getId(), cart.getUser().getId(), items);
    }
}
