package com.vti.project_e_commerce.specification;

import com.vti.project_e_commerce.entity.Order;
import com.vti.project_e_commerce.enums.OrderStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class OrderSpecification {
    public static Specification<Order> hasUser(Long userId) {
        return (root, query, cb) -> userId == null
                ? null
                : cb.equal(root.get("user").get("id"), userId);
    }

    public static Specification<Order> hasStatus(OrderStatus status) {
        return (root, query, cb) -> status == null
                ? null
                : cb.equal(root.get("status"), status);
    }

    // từ 00:00 của ngày from
    public static Specification<Order> createdFrom(LocalDate from) {
        return (root, query, cb) -> from == null
                ? null
                : cb.greaterThanOrEqualTo(
                root.<LocalDateTime>get("createdAt"), from.atStartOfDay());
    }

    // trước 00:00 của ngày sau ngày to
    public static Specification<Order> createdTo(LocalDate to) {
        return (root, query, cb) -> to == null
                ? null
                : cb.lessThan(
                root.<LocalDateTime>get("createdAt"), to.plusDays(1).atStartOfDay());
    }
}
