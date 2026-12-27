package com.vti.project_e_commerce.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
public class CartResponseDTO {
    //dto cho toàn bộ giỏ hàng
    private Long cartId;
    private Long userId;
    private List<CartItemResponseDTO> items;    //mỗi giỏ hàng có thể chứa nhiều sản phẩm, mỗi sp được biểu diễn bằng một object CartItemResponse
    private Integer selectedQuantity;   //số lượng sản phẩm đã chọn
    private Integer selectedItemCount;  //số dòng sản phẩm đã chọn
    private BigDecimal selectedTotal;   //tổng tiền sản phẩm ã chọn
    private BigDecimal cartTotal;   //tổng tiền toànboojooj giỏ hàng
    private Boolean allSelected;    //kiểm tra tất cả sản phẩm đã được chọn chưa
}
