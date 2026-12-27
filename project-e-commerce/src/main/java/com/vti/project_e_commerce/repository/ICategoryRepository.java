package com.vti.project_e_commerce.repository;

import com.vti.project_e_commerce.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface ICategoryRepository extends JpaRepository<Category, Long>, JpaSpecificationExecutor<Category> {
    boolean existsByNameAndIdNot(String name, Long id);

    boolean existsByName(String name);
}
