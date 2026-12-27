package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.dto.RoleDTO;
import com.vti.project_e_commerce.entity.Role;
import com.vti.project_e_commerce.repository.IRoleRepository;
import com.vti.project_e_commerce.service.IRoleService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImpl implements IRoleService {
    @Autowired
    private IRoleRepository roleRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public List<RoleDTO> findAll() {
        return roleRepository.findAll()
                .stream()
                .map(role -> modelMapper.map(role, RoleDTO.class))
                .toList();
    }
}
