package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.UserDTO;
import com.vti.project_e_commerce.entity.Role;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.form.ChangePasswordForm;
import com.vti.project_e_commerce.form.ProfileForm;
import com.vti.project_e_commerce.form.UserForm;
import com.vti.project_e_commerce.form.UserSearchForm;
import com.vti.project_e_commerce.repository.IRoleRepository;
import com.vti.project_e_commerce.repository.IUserRepository;
import com.vti.project_e_commerce.service.IUserService;
import com.vti.project_e_commerce.specification.UserSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IRoleRepository roleRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Page<UserDTO> findAll(Pageable pageable, UserSearchForm form) {
        Specification<User> where = Specification.allOf(
                UserSpecification.containsKeyword(form.getKeyword()),
                UserSpecification.hasRole(form.getRoleId()),
                UserSpecification.hasGender(form.getGender()));


        //Query theo điều kiện và phân trang
        Page<User> userPage = userRepository.findAll(where, pageable);

        //Đổi Page<User> sang Page<UserDTO>
        return userPage.map(user -> modelMapper.map(user, UserDTO.class));
    }

    @Override
    public UserDTO findById(Long id) {
        return userRepository.findById(id)
                .map(user -> modelMapper.map(user, UserDTO.class))
                .orElse(null);
    }

    @Override
    public void createUser(UserForm form) {

        if (userRepository.existsByUsernameAndIdNot(form.getUsername(), null)){
            throw new BusinessException(409, "Username này đã tồn tại");
        }

        if (userRepository.existsByEmailAndIdNot(form.getEmail(), null)){
            throw new BusinessException(409, "Email này đã tồn tại");
        }

        if (userRepository.existsByPhoneAndIdNot(form.getPhone(), null)){
            throw new BusinessException(409, "Số điện thoại này đã tồn tại");
        }

        //Chuyển form sang user
        User user = new User();
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setFullName(form.getFullName());
        user.setPhone(form.getPhone());
        user.setDateOfBirth(form.getDateOfBirth());
        user.setGender(form.getGender());
        user.setAddress(form.getAddress());
        Role role = roleRepository.findById(form.getRoleId())
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy role"));
        user.setRole(role);

        userRepository.save(user);
    }

    @Override
    public void updateUser(Long id, UserForm userFormUpdate) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "ID không tồn tại"));

        if (userRepository.existsByUsernameAndIdNot(userFormUpdate.getUsername(), id)){
            throw new BusinessException(409,"Username này đã tồn tại");
        }

        if (userRepository.existsByEmailAndIdNot(userFormUpdate.getEmail(), id)){
            throw new BusinessException(409, "Email này đã tồn tại");
        }

        if (userRepository.existsByPhoneAndIdNot(userFormUpdate.getPhone(), id)){
            throw new BusinessException(409, "Số điện thoại này đã tồn tại");
        }

            user.setUsername(userFormUpdate.getUsername());
            user.setEmail(userFormUpdate.getEmail());
        if (userFormUpdate.getPassword() != null && !userFormUpdate.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(userFormUpdate.getPassword()));
        }
            user.setFullName(userFormUpdate.getFullName());
            user.setPhone(userFormUpdate.getPhone());
            user.setAddress(userFormUpdate.getAddress());
        user.setDateOfBirth(userFormUpdate.getDateOfBirth());   // field mới
        user.setGender(userFormUpdate.getGender());
        if (userFormUpdate.getRoleId() != null) {
               Role role = roleRepository.findById(userFormUpdate.getRoleId())
                       .orElseThrow(() -> new BusinessException(404, "Không tìm thấy role"));
               user.setRole(role);
           }
           userRepository.save(user);

    }

    @Override
    public void deleteById(Long id) {
        userRepository.deleteById(id);
    }

    @Override
    public void updateProfile(Long id, ProfileForm form) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "ID không tồn tại"));

        if (userRepository.existsByEmailAndIdNot(form.getEmail(), id)) {
            throw new BusinessException(409, "Email này đã tồn tại");
        }

        if (form.getPhone() != null
                && userRepository.existsByPhoneAndIdNot(form.getPhone(), id)) {
            throw new BusinessException(409, "Số điện thoại này đã tồn tại");
        }

        user.setFullName(form.getFullName());
        user.setEmail(form.getEmail());
        user.setPhone(form.getPhone());
        user.setAddress(form.getAddress());
        user.setDateOfBirth(form.getDateOfBirth());
        user.setGender(form.getGender());

        userRepository.save(user);
    }

    @Override
    public void changePassword(Long id, ChangePasswordForm form) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "ID không tồn tại"));

        if (!passwordEncoder.matches(form.getOldPassword(), user.getPassword())) {
            throw new BusinessException(400, "Mật khẩu cũ không đúng");
        }
        if (passwordEncoder.matches(form.getNewPassword(), user.getPassword())) {
            throw new BusinessException(400, "Mật khẩu mới phải khác mật khẩu cũ");
        }

        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
        userRepository.save(user);
    }
}
