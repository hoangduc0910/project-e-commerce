package com.vti.project_e_commerce.form;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class ProductSearchForm {
    private String name;
    private Long categoryId;

    //Lọc theo giá
    private BigDecimal minPrice;
    private BigDecimal maxPrice;
}
