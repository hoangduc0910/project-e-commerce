package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.RoleDTO;
import com.vti.project_e_commerce.entity.Role;

import java.util.List;

public interface IRoleService {
    List<RoleDTO> findAll();
}
