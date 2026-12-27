package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.entity.Role;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.form.ForgotPasswordForm;
import com.vti.project_e_commerce.form.LoginForm;
import com.vti.project_e_commerce.form.RegisterForm;
import com.vti.project_e_commerce.form.ResetPasswordForm;
import com.vti.project_e_commerce.repository.IRoleRepository;
import com.vti.project_e_commerce.repository.IUserRepository;
import com.vti.project_e_commerce.security.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;

@Service
public class AuthService {
    @Autowired
    private IUserRepository userRepository;

    @Autowired
    private IRoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private JavaMailSender mailSender;

    public void register(RegisterForm form) {
        if (userRepository.existsByUsernameAndIdNot(form.getUsername(), null)) {
            throw new BusinessException(409, "Username này đã tồn tại");
        }
        if (userRepository.existsByEmailAndIdNot(form.getEmail(), null)) {
            throw new BusinessException(409, "Email này đã tồn tại");
        }
        if (userRepository.existsByPhoneAndIdNot(form.getPhone(), null)) {
            throw new BusinessException(409, "Số điện thoại này đã tồn tại");
        }

        Role role = roleRepository.findByName("USER")
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy role USER"));

        User user = new User();
        user.setUsername(form.getUsername());
        user.setEmail(form.getEmail());
        user.setPassword(passwordEncoder.encode(form.getPassword()));
        user.setFullName(form.getFullName());
        user.setPhone(form.getPhone());
        user.setRole(role);
        user.setAddress(form.getAddress());
        user.setDateOfBirth(form.getDateOfBirth());
        user.setGender(form.getGender());
        userRepository.save(user);
    }

    public String login(LoginForm form) {
        User user = userRepository.findByUsername(form.getUsername())
                .filter(u -> passwordEncoder.matches(form.getPassword(), u.getPassword()))
                .orElseThrow(() -> new BusinessException(401, "Sai tài khoản hoặc mật khẩu"));
        return jwtUtils.generateToken(user.getUsername());
    }

    public void forgotPassword(ForgotPasswordForm form) {
        // email không tồn tại thì không làm gì, để không lộ email nào đã đăng ký
        userRepository.findByEmail(form.getEmail()).ifPresent(user -> {
            if (user.getResetOtpExpiry() != null
                    && user.getResetOtpExpiry().isAfter(LocalDateTime.now().plusMinutes(4))) {
                return;   // vừa gửi chưa đầy 1 phút thì thôi
            }
            String otp = String.format("%06d", new SecureRandom().nextInt(1_000_000));

            user.setResetOtp(passwordEncoder.encode(otp));
            user.setResetOtpExpiry(LocalDateTime.now().plusMinutes(5));
            user.setResetOtpAttempts(0);
            userRepository.save(user);

            SimpleMailMessage mail = new SimpleMailMessage();
            mail.setTo(user.getEmail());
            mail.setSubject("Mã đặt lại mật khẩu");
            mail.setText("Mã OTP của bạn là: " + otp + ". Mã có hiệu lực trong 5 phút.");
            mailSender.send(mail);
        });
    }

    public void resetPassword(ResetPasswordForm form) {
        User user = userRepository.findByEmail(form.getEmail())
                .orElseThrow(() -> new BusinessException(400, "OTP không hợp lệ hoặc đã hết hạn"));

        if (user.getResetOtp() == null
                || user.getResetOtpExpiry().isBefore(LocalDateTime.now())
                || user.getResetOtpAttempts() >= 5) {
            throw new BusinessException(400, "OTP không hợp lệ hoặc đã hết hạn");
        }

        if (!passwordEncoder.matches(form.getOtp(), user.getResetOtp())) {
            user.setResetOtpAttempts(user.getResetOtpAttempts() + 1);
            userRepository.save(user);
            throw new BusinessException(400, "OTP không hợp lệ hoặc đã hết hạn");
        }

        user.setPassword(passwordEncoder.encode(form.getNewPassword()));
        user.setResetOtp(null);           // OTP chỉ dùng một lần
        user.setResetOtpExpiry(null);
        user.setResetOtpAttempts(null);
        userRepository.save(user);
    }
}