package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.RoleDTO;
import com.vti.project_e_commerce.entity.Role;
import com.vti.project_e_commerce.service.IRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin("*")
public class RoleController {
    @Autowired
    private IRoleService roleService;

    @GetMapping("api/v1/roles")
    public ResponseEntity<List<RoleDTO>> findAll(){
        return new ResponseEntity<>(roleService.findAll(), HttpStatus.OK);
    }
}
