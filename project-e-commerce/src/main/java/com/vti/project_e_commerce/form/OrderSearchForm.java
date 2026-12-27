package com.vti.project_e_commerce.form;

import com.vti.project_e_commerce.enums.OrderStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OrderSearchForm {
    private OrderStatus status; //trạng thái đơn hàng
    private Long userId;
    private LocalDate fromDate;     //từ ngày
    private LocalDate toDate;       //đến ngày
}
