package com.vti.project_e_commerce.service.impl;

import com.vti.project_e_commerce.repository.IOrderItemRepository;
import com.vti.project_e_commerce.service.IOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderItemServiceImpl implements IOrderItemService {
    @Autowired
    private IOrderItemRepository orderItemRepository;
}
