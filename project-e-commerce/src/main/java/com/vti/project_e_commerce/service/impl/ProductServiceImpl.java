package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.ProductDTO;
import com.vti.project_e_commerce.entity.Category;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.exception.BusinessException;
import com.vti.project_e_commerce.form.ProductForm;
import com.vti.project_e_commerce.form.ProductSearchForm;
import com.vti.project_e_commerce.repository.ICategoryRepository;
import com.vti.project_e_commerce.repository.IProductRepository;
import com.vti.project_e_commerce.service.IProductService;
import com.vti.project_e_commerce.specification.ProductSpecification;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements IProductService {
    @Autowired
    private IProductRepository productRepository;

    @Autowired
    private ICategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Page<ProductDTO> findAll(Pageable pageable, ProductSearchForm form) {
        Specification<Product> where = Specification.allOf(   // nối bằng AND
                ProductSpecification.nameContains(form.getName()),
                ProductSpecification.hasCategory(form.getCategoryId()),
                ProductSpecification.priceFrom(form.getMinPrice()),
                ProductSpecification.priceTo(form.getMaxPrice()));

        return productRepository.findAll(where, pageable)
                .map(product -> modelMapper.map(product, ProductDTO.class));
    }

    @Override
    public ProductDTO findById(Long id) {
        return productRepository.findById(id)
                .map(product -> modelMapper.map(product, ProductDTO.class))
                .orElse(null);
    }

    @Override
    public void createProduct(ProductForm form) {
        //Chuyển form sang product
        Product product = new Product();
        product.setName(form.getName());
        product.setDescription(form.getDescription());
        product.setPrice(form.getPrice());
        product.setQuantity(form.getQuantity());
        product.setImageUrl(form.getImageUrl());
        Category category = categoryRepository.findById(form.getCategoryId())
                .orElseThrow(() -> new BusinessException(404, "Không tìm thấy category"));
        product.setCategory(category);
        productRepository.save(product);
    }

    @Override
    public void updateProduct(Long id, ProductForm productUpdateForm) {

        Product product = productRepository.findById(id).orElseThrow(() -> new BusinessException(404, "ID không tồn tại"));

            product.setName(productUpdateForm.getName());
            product.setDescription(productUpdateForm.getDescription());
            product.setPrice(productUpdateForm.getPrice());
            product.setQuantity(productUpdateForm.getQuantity());
            product.setImageUrl(productUpdateForm.getImageUrl());
            Category category = categoryRepository.findById(productUpdateForm.getCategoryId())
                    .orElseThrow(() -> new BusinessException(404, "Không tìm thấy category"));
            product.setCategory(category);

            productRepository.save(product);

    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }
}
