package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.service.IOrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("*")
public class OrderItemController {
    @Autowired
    private IOrderItemService orderItemService;
}
