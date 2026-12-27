package com.vti.project_e_commerce.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderItemResponseDTO {
    //Dto trả về dữ liệu từng món: tên, số lượng, đơn giá
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal unitPrice;
}
