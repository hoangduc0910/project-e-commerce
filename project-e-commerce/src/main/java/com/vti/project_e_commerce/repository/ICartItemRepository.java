package com.vti.project_e_commerce.repository;

import com.vti.project_e_commerce.dto.CartItemSelectionRequestDTO;
import com.vti.project_e_commerce.entity.Cart;
import com.vti.project_e_commerce.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface ICartItemRepository extends JpaRepository<CartItem, Long>, JpaSpecificationExecutor<CartItem> {
    //Tìm sản phẩm dựa trên giỏ hàng và id sản phẩm
    Optional<CartItem> findByCartIdAndProductId(Long cartId, Long productId);

    //Lấy danh sách cartItem
    List<CartItem> findByCartId(Long cartId);

    void deleteByCartId(Long cartId);

    //tìm item theo id và giỏ hàng chứa item đó
    Optional<CartItem> findByIdAndCartId(Long id, Long cartId);//tìm id của item và giỏ hàng chứa item có id đó

    List<CartItem> findByCartUserIdAndSelectedTrue(Long userId);

    //tim danh sách item có trạng thái được chọn
//    List<CartItem> findByCartIdAndSelectedTrue(Long cartId);
}
