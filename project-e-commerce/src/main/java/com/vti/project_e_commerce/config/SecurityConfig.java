package com.vti.project_e_commerce.config;

import com.vti.project_e_commerce.security.JwtFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    private final JwtFilter jwtFilter;

    //Do có từ khóa final, thuộc tính này bắt buộc phải được gán giá trị khi khởi tạo đối tượng
    public SecurityConfig(JwtFilter jwtFilter) {
        this.jwtFilter = jwtFilter;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {

        http.csrf(csrf -> csrf.disable())
                .cors(Customizer.withDefaults())

                // Không sử dụng Session để lưu trạng thái đăng nhập
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )
                .authorizeHttpRequests(author -> author
                        .requestMatchers("/error").permitAll()



                        // 1. API không cần đăng nhập
                        .requestMatchers(
                                "/api/v1/auth/login",
                                "/api/v1/auth/register",
                                "/api/v1/auth/forgot-password",
                                "/api/v1/auth/reset-password"
                        ).permitAll()

                        // 2. Xem danh sách Role
                        .requestMatchers(HttpMethod.GET, "/api/v1/roles")
                        .permitAll()

                        // 3. Xem sản phẩm và danh mục
                        .requestMatchers(HttpMethod.GET,
                                "/api/v1/products/**",
                                "/api/v1/categories/**"
                        ).permitAll()

                        // Hồ sơ cá nhân: chỉ cần đăng nhập (cả GET và PUT)
                        .requestMatchers("/api/v1/users/me", "/api/v1/users/me/password").authenticated()//chỉ cần đăng nhập

                        // 4. Quản lý User - chỉ ADMIN
                        .requestMatchers("/api/v1/users/**")
                        .hasAuthority("ADMIN")

                        // 5. Quản lý Role - chỉ ADMIN
                        .requestMatchers("/api/v1/roles/**")
                        .hasAuthority("ADMIN")

                        // 6. Quản lý sản phẩm
                        .requestMatchers(HttpMethod.POST, "/api/v1/products/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/v1/products/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/products/**")
                        .hasAuthority("ADMIN")

                        // 7. Quản lý danh mục
                        .requestMatchers(HttpMethod.POST, "/api/v1/categories/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.PUT, "/api/v1/categories/**")
                        .hasAuthority("ADMIN")

                        .requestMatchers(HttpMethod.DELETE, "/api/v1/categories/**")
                        .hasAuthority("ADMIN")

                        // 8. Cập nhật trạng thái đơn hàng - ADMIN
                        .requestMatchers(HttpMethod.PUT, "/api/v1/orders/*/status")
                        .hasAuthority("ADMIN")

                        // 9. Các API còn lại phải đăng nhập
                        .anyRequest().authenticated()
                )

                // Đăng ký JwtFilter
                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}
