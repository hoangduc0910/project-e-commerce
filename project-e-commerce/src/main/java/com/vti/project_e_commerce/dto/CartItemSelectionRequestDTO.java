package com.vti.project_e_commerce.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CartItemSelectionRequestDTO {
    //dto cho chọn và hủy chọn sản phẩm
    //chỉ hiển th trạng thái đang được chọn hoặc không(select) ko hiển thị các trường khác
    @NotNull(message = "Selected can't null")
    private boolean selected;
}
