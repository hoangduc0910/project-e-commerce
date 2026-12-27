package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.repository.ICartItemRepository;
import com.vti.project_e_commerce.service.ICartItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartItemServiceImpl implements ICartItemService {
    @Autowired
    private ICartItemRepository cartItemRepository;
}
