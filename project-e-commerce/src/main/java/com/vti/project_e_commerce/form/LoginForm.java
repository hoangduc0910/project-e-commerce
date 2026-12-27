package com.vti.project_e_commerce.form;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginForm {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}