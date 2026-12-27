package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.CategoryDTO;
import com.vti.project_e_commerce.entity.Category;
import com.vti.project_e_commerce.entity.User;
import com.vti.project_e_commerce.form.CategoryForm;
import com.vti.project_e_commerce.service.ICategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/categories")
@Validated
public class CategoryController {
    @Autowired
    private ICategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryDTO>>  findAll() {
        return new ResponseEntity<>(categoryService.findAll(), HttpStatus.OK);

    }

    @GetMapping("/{id}")
    public ResponseEntity<CategoryDTO> findById(@PathVariable(name = "id") Long id) {
        return new  ResponseEntity<>(categoryService.findById(id), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<Void> createCategory(@RequestBody @Valid CategoryForm form){
        categoryService.createCategory(form);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @PutMapping(("/{id}"))
    public ResponseEntity<Void> updateCategory(@PathVariable Long id, @RequestBody @Valid CategoryForm form){
        categoryService.updateCategory(id, form);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable(name = "id") Long id){
        categoryService.deletById(id);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
