package com.vti.project_e_commerce.controller;

import com.vti.project_e_commerce.dto.CreateOrderRequestDTO;
import com.vti.project_e_commerce.dto.OrderResponseDTO;
import com.vti.project_e_commerce.dto.UpdateOrderStatusRequestDTO;
import com.vti.project_e_commerce.form.OrderSearchForm;
import com.vti.project_e_commerce.security.CustomUserDetails;
import com.vti.project_e_commerce.service.IOrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin("*")
@RequestMapping("api/v1/orders")
@Validated
public class OrderController {
    @Autowired
    private IOrderService orderService;

    //Tạo đơn hàng(order)
    @PostMapping
    public ResponseEntity<OrderResponseDTO> create(
            @AuthenticationPrincipal CustomUserDetails me,   // CŨ: @PathVariable Long userId
            @RequestBody @Valid CreateOrderRequestDTO request) {
        OrderResponseDTO response = orderService.createOrder(me.getId(), request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<OrderResponseDTO>> getOrders(
            @AuthenticationPrincipal CustomUserDetails me,
            @PageableDefault(sort = "createdAt", direction = Sort.Direction.DESC) Pageable pageable,
            OrderSearchForm form) {
        form.setUserId(me.getId()); // chỉ lấy đơn của người đang đăng nhập
        return new ResponseEntity<>(orderService.findAll(pageable, form), HttpStatus.OK);
    }

    //xem chi tiết 1 đơn
    @GetMapping("/{orderId}")
    public ResponseEntity<OrderResponseDTO> getOrder(
            @AuthenticationPrincipal CustomUserDetails me,
            @PathVariable Long orderId) {
        return new ResponseEntity<>(orderService.getOrder(me.getId(), orderId), HttpStatus.OK);  // mới: me.getId()
    }

    //Hủy đơn hàng(Chỉ hủy khi đơn hàng đang ở trạng thái PENDING)
    @PutMapping("/{orderId}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(
            @AuthenticationPrincipal CustomUserDetails me,
            @PathVariable Long orderId) {
        OrderResponseDTO response = orderService.cancelOrder(me.getId(), orderId);  // mới: me.getId()
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    //Cập nhật trạng thái đơn hàng(admin)
    @PutMapping("/{orderId}/status")
    public ResponseEntity<OrderResponseDTO> updateStatus(
            @PathVariable Long orderId,
            @RequestBody @Valid UpdateOrderStatusRequestDTO request) {
        OrderResponseDTO response = orderService.updateStatus(orderId, request);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}

