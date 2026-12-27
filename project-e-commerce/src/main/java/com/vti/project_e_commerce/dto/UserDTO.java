package com.vti.project_e_commerce.dto;

import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.enums.Gender;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.Objects;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {
    private String username;
    private String email;
    private String fullName;
    private String phone;
    private String address;
    private LocalDate dateOfBirth;
    private Gender gender;

    private Long roleId;
    private String roleName;
    public UserDTO(User user) {
        this.username = user.getUsername();
        this.email = user.getEmail();
        this.fullName = user.getFullName();
        this.phone = user.getPhone();
        this.dateOfBirth = user.getDateOfBirth();
        this.gender = user.getGender();
        this.address = user.getAddress();

        if (Objects.nonNull(user.getRole())) {
            this.roleId = user.getRole().getId();
            this.roleName = user.getRole().getName();
        }
    }
}
