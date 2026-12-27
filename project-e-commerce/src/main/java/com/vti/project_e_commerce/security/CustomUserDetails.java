package com.vti.project_e_commerce.security;

import com.vti.project_e_commerce.entity.User;
import lombok.Getter;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Getter
public class CustomUserDetails implements UserDetails { //Hồ sơ đăng nhập
    private final Long id;
    private final String username;
    private final String password;
    private final Collection<? extends GrantedAuthority> authorities;
    //Spring Security sử dụng kiểu GrantedAuthority để quản lý và kiểm tra quyền truy cập(không khai báo String role)


    public CustomUserDetails(User user) {
        this.id = user.getId();
        this.username = user.getUsername();
        this.password = user.getPassword();
        this.authorities = List.of(new SimpleGrantedAuthority(user.getRole().getName())); //chuyển Role trong database thành quyền mà Spring Security hiểu được
    }


    //Spring Security sử dụng 4 phương thức này để kiểm tra trạng thái tài khoản trước khi cho phép đăng nhập
    //trả về true điều kiện đó được thỏa mãn, tài khoản được phép hoạt động
    @Override
    public boolean isAccountNonExpired() {  //Tài khoản hết hạn.
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {   //Tài khoản bị khóa
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {  //Mật khẩu hết hạn
        return true;
    }

    @Override
    public boolean isEnabled() {    //Tài khoản bị vô hiệu hóa
        return true;
    }
}
