package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.UserDTO;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.form.ChangePasswordForm;
import com.vti.project_e_commerce.form.ProfileForm;
import com.vti.project_e_commerce.form.UserForm;
import com.vti.project_e_commerce.form.UserSearchForm;
import com.vti.project_e_commerce.security.CustomUserDetails;
import com.vti.project_e_commerce.service.IRoleService;
import com.vti.project_e_commerce.service.IUserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/users")
@Validated
public class UserController {
    @Autowired
    private IUserService userService;

    @Autowired
    private IRoleService roleService;

    @GetMapping()
    public ResponseEntity<Page<UserDTO>> findAll(
            @PageableDefault(sort = "id") Pageable pageable,
            UserSearchForm form){
        return new ResponseEntity<>(userService.findAll(pageable, form),HttpStatus.OK);
    }

    @GetMapping("/{id}") //localhost:8080/api/v1/users/1
    public ResponseEntity<UserDTO> findById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>( userService.findById(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Void> createUser(@RequestBody @Valid UserForm form){
         userService.createUser(form);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping(("/{id}"))
    public ResponseEntity<Void> updateUser(@PathVariable Long id, @RequestBody @Valid UserForm form){
        userService.updateUser(id, form);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Long id){
    userService.deleteById(id);
    return new ResponseEntity<>(HttpStatus.OK);
    }

    @GetMapping("/me")
    public ResponseEntity<UserDTO> getMyProfile(
            @AuthenticationPrincipal CustomUserDetails currentUser) {
        return ResponseEntity.ok(userService.findById(currentUser.getId()));
    }

    @PutMapping("/me")
    public ResponseEntity<Void> updateMyProfile(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @RequestBody @Valid ProfileForm form) {
        userService.updateProfile(currentUser.getId(), form);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/me/password")
    public ResponseEntity<Void> changePassword(
            @AuthenticationPrincipal CustomUserDetails currentUser,
            @RequestBody @Valid ChangePasswordForm form) {
        userService.changePassword(currentUser.getId(), form);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
