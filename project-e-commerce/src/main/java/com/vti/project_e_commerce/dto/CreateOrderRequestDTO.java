package com.vti.project_e_commerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateOrderRequestDTO {
    //DTO nhận request(dữ liệu) từ khách hàng Sđt, địa chỉ
    @NotBlank @Size(max = 255)
    private String address;

    @NotBlank
    @Size(max = 20)
    private String phone;
}
