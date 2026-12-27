package com.vti.project_e_commerce.security;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtFilter extends OncePerRequestFilter {
    //xác thực người dùng khi gọi api
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private CustomUserDetailsService userDetailsService;    //tìm thông tin người dùng qua username

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String header = request.getHeader("Authorization");

        if (header != null && header.startsWith("Bearer ")) {   //điều kiện
            try {
                String username = jwtUtils.getUsername(header.substring(7));    //lấy username từ vị trí index 7
                UserDetails user = userDetailsService.loadUserByUsername(username);
                //lấy ttin người dùng qua hàm load ở service (username, password, danh sách quyền)


            // ghi nhận "người này đã đăng nhập"
            SecurityContextHolder.getContext().setAuthentication(
                //tạo ra 1 đối tượng Authentication
                new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities()));
                //user	thkông tin người dùng
                //null	hông cần lưu password tại đây
                //user.getAuthorities()	Danh sách quyền của người dùng
            } catch (JwtException | IllegalArgumentException | UsernameNotFoundException e) {
                SecurityContextHolder.clearContext(); // token không hợp lệ
            }
        }

        filterChain.doFilter(request, response); // cho request đi tiếp
    }

    //.getContext: lấy SecurityContext hiện tại
    //.setAuthentication: lưu thông tin xác thực của người dùng vào SecurityContext
}

//1. Người dùng nhập username và password.
//2. Backend kiểm tra thông tin đăng nhập.
//3. Backend tạo JWT và trả về cho người dùng.
//4. Frontend lưu JWT để gửi kèm trong những request tiếp theo.

//JWT	Giúp xác thực người dùng qua nhiều request mà không cần nhập lại mật khẩu
//SecurityContextHolder	Giữ thông tin xác thực của người dùng trong request hiện tại để Spring Security sử dụng