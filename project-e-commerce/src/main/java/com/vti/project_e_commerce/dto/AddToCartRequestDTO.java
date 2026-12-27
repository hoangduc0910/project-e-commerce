package com.vti.project_e_commerce.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AddToCartRequestDTO {
    //user chỉ cần nhận được 2 thuộc tính
    @NotNull(message = "Product id can't null")
    @Positive(message = "Product id must be greater than 0")
    private Long productId;     //id sản phẩm muốn thêm

    @NotNull(message = "Quantity can't null")
    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;   //số lương muốn thêm
}
