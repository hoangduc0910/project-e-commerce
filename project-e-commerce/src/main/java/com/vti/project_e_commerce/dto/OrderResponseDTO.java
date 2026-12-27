package com.vti.project_e_commerce.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderResponseDTO {
    //DTO trả về response đơn hàng vừa đặt: mã đơn hàng, trạng thái, tổng tiền,...
    private Long id;
    private String status;
    private BigDecimal totalAmount;
    private String address;
    private String phone;
    private LocalDateTime createdAt;
    private List<OrderItemResponseDTO> items;
}
