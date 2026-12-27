package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.UserDTO;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.form.ChangePasswordForm;
import com.vti.project_e_commerce.form.ProfileForm;
import com.vti.project_e_commerce.form.UserForm;
import com.vti.project_e_commerce.form.UserSearchForm;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUserService {

    Page<UserDTO> findAll(Pageable pageable, UserSearchForm form);

    UserDTO findById(Long id);

    void createUser(UserForm form);

    void updateUser(Long id, UserForm form);

    void deleteById(Long id);

    void updateProfile(Long id, @Valid ProfileForm form);

    void changePassword(Long id, ChangePasswordForm form);
}
