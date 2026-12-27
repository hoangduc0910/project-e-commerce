package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.CategoryDTO;
import com.vti.project_e_commerce.entity.Category;
import com.vti.project_e_commerce.form.CategoryForm;

import java.util.List;

public interface ICategoryService {
    List<CategoryDTO> findAll();

    CategoryDTO findById(Long id);

    void createCategory(CategoryForm form);

    void updateCategory(Long id, CategoryForm form);

    void deletById(Long id);
}
