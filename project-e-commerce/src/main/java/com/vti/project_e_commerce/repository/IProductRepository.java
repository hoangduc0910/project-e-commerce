package com.vti.project_e_commerce.repository;

import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface IProductRepository extends JpaRepository<Product, Long>, JpaSpecificationExecutor<Product> {
    @Override
    @EntityGraph(attributePaths = "category") // lấy luôn category, tránh N+1
    Page<Product> findAll(Specification<Product> spec, Pageable pageable);
}
