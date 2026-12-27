package com.vti.project_e_commerce.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateCartItemRequestDTO {
    @NotNull(message = "Quantity can't null")
    @Positive(message = "Quantity must be greater than 0")
    private Integer quantity;
}
