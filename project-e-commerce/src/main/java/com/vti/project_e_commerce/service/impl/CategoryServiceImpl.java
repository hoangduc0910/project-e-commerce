package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.CategoryDTO;
import com.vti.project_e_commerce.entity.Category;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.form.CategoryForm;
import com.vti.project_e_commerce.repository.ICategoryRepository;
import com.vti.project_e_commerce.service.ICategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements ICategoryService {
    @Autowired
    private ICategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<CategoryDTO> findAll() {
        return categoryRepository.findAll()
                .stream()
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .toList();
    }

    @Override
    public CategoryDTO findById(Long id) {
        return categoryRepository.findById(id)
                .map(category -> modelMapper.map(category, CategoryDTO.class))
                .orElse(null);
    }

    @Override
    public void createCategory(CategoryForm form) {
        if (categoryRepository.existsByName(form.getName())) {
            throw new BusinessException(409, "Tên category đã tồn tại");
        }

        Category category = new Category();
        category.setName(form.getName());
        categoryRepository.save(category);
    }

    @Override
    public void updateCategory(Long id, CategoryForm categoryUpdateForm) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "ID không tồn tại"));

        if (categoryRepository.existsByNameAndIdNot(categoryUpdateForm.getName(), id)) {
            throw new BusinessException(409, "Tên category đã tồn tại");
        }

        category.setName(categoryUpdateForm.getName());
        categoryRepository.save(category);
    }

    @Override
    public void deletById(Long id) {
        categoryRepository.deleteById(id);
    }
}
