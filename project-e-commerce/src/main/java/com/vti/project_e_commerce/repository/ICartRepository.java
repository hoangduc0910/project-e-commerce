package com.vti.project_e_commerce.repository;

import com.vti.project_e_commerce.entity.Cart;
import com.vti.project_e_commerce.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface ICartRepository extends JpaRepository<Cart, Long>, JpaSpecificationExecutor<Cart> {
    Optional<Cart> findByUserId(Long userId);  //tìm cart có cart.user.id = userId


}
