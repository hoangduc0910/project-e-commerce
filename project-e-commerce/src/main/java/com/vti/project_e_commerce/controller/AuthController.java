package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.form.ForgotPasswordForm;
import com.vti.project_e_commerce.form.LoginForm;
import com.vti.project_e_commerce.form.RegisterForm;
import com.vti.project_e_commerce.form.ResetPasswordForm;
import com.vti.project_e_commerce.service.impl.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/auth")
public class AuthController {
    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterForm form) {
        authService.register(form);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> login(@RequestBody @Valid LoginForm form) {
        return ResponseEntity.ok(Map.of("token", authService.login(form)));
    }

    @PostMapping("/forgot-password")
    public ResponseEntity<Void> forgotPassword(@RequestBody @Valid ForgotPasswordForm form) {
        authService.forgotPassword(form);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Void> resetPassword(@RequestBody @Valid ResetPasswordForm form) {
        authService.resetPassword(form);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}