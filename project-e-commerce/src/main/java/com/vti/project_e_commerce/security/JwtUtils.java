package com.vti.project_e_commerce.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtils { //JwtUtils là class chịu trách nhiệm tạo Token, xác minh Token và lấy thông tin từ Token.

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiration}")
    private long expiration;

    // đổi chuỗi secret thành key
    private SecretKey getKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        //secret.getBytes(StandardCharsets.UTF_8)) chuyển chuỗi secret thành mảng byte.
        //Keys.hmacShaKeyFor: sử dụng thư viện JJWT để tạo đối tượng SecretKey từ mảng byte
    }

    // tạo token khi đăng nhập thành công
    public String generateToken(String username) {
        return Jwts.builder()
                .subject(username)  //đưa username vào token
                .issuedAt(new Date(System.currentTimeMillis())) //lưu thời điểm Token được tạo.
                .expiration(new Date(System.currentTimeMillis() + expiration))  //tính thời gian hết hạn (thời gian hiện tại + thời gian experation)
                .signWith(getKey()) //ký token
                .compact(); //chuyển jwtbuilder thành token hoàn chỉnh
    }

    // đọc username; token sai hoặc hết hạn sẽ ném lỗi
    public String getUsername(String token) {
        return Jwts.parser()
                .verifyWith(getKey())   // đưa key cho jwt.parser để tiến hành ktra token
                .build()
                .parseSignedClaims(token)   // kiểm tra chữ ký và hạn của token (ko hợp lệ hoặc hết hạn trả ra exception)
                .getPayload()   //lấy phần payload trong token (username, thời điểm tạo tk, thời điểm hết hạn)
                .getSubject();  //lấy username được lưu trong subject
    }
}
