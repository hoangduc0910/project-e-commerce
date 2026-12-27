package com.vti.project_e_commerce.specification;

import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.enums.Gender;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification {
    // Tìm gần đúng theo username, họ tên, email hoặc phone
    public static Specification<User> containsKeyword(String keyword) {
        return (root, query, cb) -> {
            if (keyword == null || keyword.isBlank()) {
                return null; // không nhập thì bỏ qua
            }
            String pattern = "%" + keyword.trim() + "%";
            return cb.or(
                    cb.like(root.get("username"), pattern),
                    cb.like(root.get("fullName"), pattern),
                    cb.like(root.get("email"), pattern),
                    cb.like(root.get("phone"), pattern));
        };
    }
    // Lọc đúng theo role
    public static Specification<User> hasRole(Long roleId) {
        return (root, query, cb) -> roleId == null
                ? null
                : cb.equal(root.get("role").get("id"), roleId);
    }

    public static Specification<User> hasGender(Gender gender) {
        return (root, query, cb) ->
                gender == null ? cb.conjunction() : cb.equal(root.get("gender"), gender);
    }
}
