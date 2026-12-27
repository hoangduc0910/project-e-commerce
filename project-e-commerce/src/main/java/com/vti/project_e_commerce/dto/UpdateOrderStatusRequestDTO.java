package com.vti.project_e_commerce.dto;

import com.vti.project_e_commerce.enums.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UpdateOrderStatusRequestDTO {
    //DTO cập nhật trạng thái đơn hàng
    @NotNull(message = "Trạng thái không được để trống")
    private OrderStatus status;
}
