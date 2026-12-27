package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.ProductDTO;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.form.ProductForm;
import com.vti.project_e_commerce.form.ProductSearchForm;
import com.vti.project_e_commerce.service.IProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/products")
@Validated
public class ProductController {
    @Autowired
    private IProductService productService;

    @GetMapping
    public ResponseEntity<Page<ProductDTO>> findAll(
            @PageableDefault(sort = "id") Pageable pageable,
            ProductSearchForm form) {
        return new ResponseEntity<>(productService.findAll(pageable, form),HttpStatus.OK);
    }

    @GetMapping("/{id}") //localhost:8080/api/v1/users/1
    public ResponseEntity<ProductDTO> findById(@PathVariable(name = "id") Long id){
        return new ResponseEntity<>(productService.findById(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Void> createProduct(@RequestBody @Valid ProductForm form){
        productService.createProduct(form);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping(("/{id}"))
    public ResponseEntity<Void> updateProduct(@PathVariable Long id, @RequestBody @Valid ProductForm form){
        productService.updateProduct(id, form);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Long id){
        productService.deleteById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }


}
