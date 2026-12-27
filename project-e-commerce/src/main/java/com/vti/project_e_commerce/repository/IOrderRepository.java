package com.vti.project_e_commerce.repository;

import com.vti.project_e_commerce.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;

public interface IOrderRepository extends JpaRepository<Order, Long>, JpaSpecificationExecutor<Order> {
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);  // đơn mới nhất lên đầu

    Optional<Order> findByIdAndUserId(Long id, Long userId);

    @Override
    @EntityGraph(attributePaths = "user") //
    Page<Order> findAll(Specification<Order> spec, Pageable pageable);
}
