package com.vti.project_e_commerce.form;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProductForm {

    @NotBlank(message = "Tên sản phẩm không ược bỏ trống")
    @Length(max = 200, message = "Tên sản phẩm phải dưới 200 ký tự")
    private String name;

    @Length(max = 5000, message = "Mô tả sản phẩm phải dưới 5000 ký tự")
    private String description;

    @NotNull(message = "Giá sản phẩm không được bỏ trống")
    @Positive(message = "Giá sản phẩm phải trên 0")
    @Digits(integer = 10, fraction = 2, message = "Giá: tối đa 10 chữ số nguyên, 2 chữ số thập phân")
    private BigDecimal price;

    @NotNull(message = "Số lượng không được bỏ trống")
    @PositiveOrZero(message = "Số lượng phải từ 0 trở lên")
    private Integer quantity;

    @Length(max = 500, message = "Image url không được vượt quá 500 ký tự")
    private String imageUrl;

    @NotNull(message = "Category id không được để trống")
    @Positive(message = "Category id phải lớn hơn 0")
    private Long categoryId;
}
