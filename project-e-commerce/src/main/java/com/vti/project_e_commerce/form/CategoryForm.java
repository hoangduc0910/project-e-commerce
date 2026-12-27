package com.vti.project_e_commerce.form;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@NoArgsConstructor
public class CategoryForm {
    @NotBlank(message = "Tên không được bỏ trống")
    @Length(max = 150, message = "Không được vượt quá 150 ký tự")
    private String name;
}
