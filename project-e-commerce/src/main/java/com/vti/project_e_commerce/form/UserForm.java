package com.vti.project_e_commerce.form;

import com.vti.project_e_commerce.enums.Gender;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserForm {

    @NotBlank(message = "Tên đăng nhập không được bỏ trống")
    @Length(min = 6, max = 100, message = "Username must be between 6 and 100 characters long" )
    private String username;

    @NotBlank(message = "Email không được bỏ trống")
    @Email
    @Length(min = 6, max = 100, message = "Email must be between 6 and 100 characters long")
    private String email;

    @NotBlank(message = "Mật khẩu không được bỏ trống")
    @Length(min = 6, max = 72, message = "Mật khâ phải từ 6-72 ký tự")
    @Pattern(
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[^A-Za-z0-9])[\\x21-\\x7E]+$",
            message = "Password cần chữ hoa, chữ thường, số, ký tự đặc biệt, không dấu và không khoảng trắng"
    )
    private String password;

    @NotBlank(message = "Họ và tên không được bỏ trống")
    @Length(min = 6, max = 100, message = "Họ và tên phải từ 6-100 ký tự")
    private String fullName;

    @NotBlank(message = "Địa chỉ không được bỏ trống")
    @Length(min = 6, max = 100, message = "Địa chỉ phải từ 6-100 ký tự")
    private String address;

    @Past(message = "Ngày sinh phải ở quá khứ")
    private LocalDate dateOfBirth;

    @NotNull(message = "Giới tính không được để trống")
    private Gender gender;

    @NotBlank
    @Pattern(
            regexp = "^(0|\\+84)(3|5|7|8|9)\\d{8}$",
            message = "Số điện thoại không hợp lệ (VD: 0912345678 hoặc +84912345678)"
    )
    private String phone;

    @NotNull(message = "Role id không được để trống")
    @Positive(message = "Role id phải lớn hơn 0")
    private Long roleId;

}

