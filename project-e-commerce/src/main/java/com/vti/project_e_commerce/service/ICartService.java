package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.*;
import com.vti.project_e_commerce.entity.CartItem;

import java.util.List;

public interface ICartService  {
    CartItemResponseDTO  addToCart(Long userId, AddToCartRequestDTO request);

    CartResponseDTO getCart(Long userId);

    void updateCartItem(Long userId ,Long cartItemId, UpdateCartItemRequestDTO request);

    void deleteCartItem(Long userId, Long cartItemId);

    void clearCart(Long userId);

    void cartItemSelection(Long userId, Long cartItemId, CartItemSelectionRequestDTO request);

    CartResponseDTO selectAllCartItems(Long userId, CartItemSelectionRequestDTO request);
}
