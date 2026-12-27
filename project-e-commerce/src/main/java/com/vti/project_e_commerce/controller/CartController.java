package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.*;
import com.vti.project_e_commerce.security.CustomUserDetails;
import com.vti.project_e_commerce.service.ICartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/carts")
@Validated
public class CartController {
    @Autowired
    private ICartService cartService;

    @PostMapping("/items")
    public ResponseEntity<CartItemResponseDTO> addToCart(
            @AuthenticationPrincipal CustomUserDetails me,
            @RequestBody @Valid AddToCartRequestDTO request) {
        return new ResponseEntity<>(cartService.addToCart(me.getId(), request), HttpStatus.OK);
    }

    //xem toàn bộ sản phẩm trong giỏ hàng
    @GetMapping
    public ResponseEntity<CartResponseDTO> getCart(
            @AuthenticationPrincipal CustomUserDetails me) {
        return new ResponseEntity<>(cartService.getCart(me.getId()), HttpStatus.OK);
    }

    @PutMapping("/items/{cartItemId}")
    public ResponseEntity<Void> updateCartItem(
            @AuthenticationPrincipal CustomUserDetails me,
            @PathVariable Long cartItemId,
            @RequestBody @Valid UpdateCartItemRequestDTO request) {
        cartService.updateCartItem(me.getId(), cartItemId, request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/items/{cartItemId}")
    public ResponseEntity<Void> deleteCartItem(
            @AuthenticationPrincipal CustomUserDetails me,
            @PathVariable Long cartItemId) {
        cartService.deleteCartItem(me.getId(), cartItemId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/items")
    public ResponseEntity<Void> clearCart(
            @AuthenticationPrincipal CustomUserDetails me) {
        cartService.clearCart(me.getId());
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("/items/{cartItemId}/selection")
    public ResponseEntity<Void> cartItemSelection(
            @AuthenticationPrincipal CustomUserDetails me,
            @PathVariable Long cartItemId,
            @RequestBody @Valid CartItemSelectionRequestDTO request) {
        cartService.cartItemSelection(me.getId(), cartItemId, request);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    //Chọn tất cả sản phẩm
    @PutMapping("/selection")
    public ResponseEntity<CartResponseDTO> selectAllCartItems(
            @AuthenticationPrincipal CustomUserDetails me,
            @RequestBody @Valid CartItemSelectionRequestDTO request) {
        return new ResponseEntity<>(cartService.selectAllCartItems(me.getId(), request), HttpStatus.OK);
    }
}