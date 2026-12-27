package com.vti.project_e_commerce.specification;

import com.vti.project_e_commerce.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {
    public static Specification<Product> nameContains(String name) {
        return (root, query, cb) -> name == null || name.isBlank()
                ? null   // null = bỏ qua điều kiện này
                : cb.like(root.get("name"), "%" + name.trim() + "%");
    }

    public static Specification<Product> hasCategory(Long categoryId) {
        return (root, query, cb) -> categoryId == null
                ? null
                : cb.equal(root.get("category").get("id"), categoryId);
    }

    public static Specification<Product> priceFrom(BigDecimal min) {
        return (root, query, cb) -> min == null
                ? null
                : cb.greaterThanOrEqualTo(root.<BigDecimal>get("price"), min);
    }

    public static Specification<Product> priceTo(BigDecimal max) {
        return (root, query, cb) -> max == null
                ? null
                : cb.lessThanOrEqualTo(root.<BigDecimal>get("price"), max);
    }
}
