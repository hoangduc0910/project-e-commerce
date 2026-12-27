package com.vti.project_e_commerce.service;

import com.vti.project_e_commerce.dto.CreateOrderRequestDTO;
import com.vti.project_e_commerce.dto.OrderResponseDTO;
import com.vti.project_e_commerce.dto.UpdateOrderStatusRequestDTO;
import com.vti.project_e_commerce.form.OrderSearchForm;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface IOrderService {
    OrderResponseDTO createOrder(Long userId, CreateOrderRequestDTO request);

    Page<OrderResponseDTO> findAll(Pageable pageable, OrderSearchForm form);

    OrderResponseDTO getOrder(Long userId, Long orderId);

    OrderResponseDTO cancelOrder(Long userId, Long orderId);

    OrderResponseDTO updateStatus(Long orderId, UpdateOrderStatusRequestDTO request);
}
