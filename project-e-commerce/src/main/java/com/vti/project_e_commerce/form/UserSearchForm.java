package com.vti.project_e_commerce.form;

import com.vti.project_e_commerce.enums.Gender;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserSearchForm {
    private String keyword; // tìm theo username, họ tên, email, phone
    private Long roleId;    // lọc theo role
    private Gender gender;
}
