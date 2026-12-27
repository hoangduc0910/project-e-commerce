package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.ProductDTO;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.form.ProductForm;
import com.vti.project_e_commerce.form.ProductSearchForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IProductService {
    Page<ProductDTO> findAll(Pageable pageable, ProductSearchForm form);

    ProductDTO findById(Long id);

    void createProduct(ProductForm form);

    void updateProduct(Long id, ProductForm form);

    void deleteById(Long id);
}
