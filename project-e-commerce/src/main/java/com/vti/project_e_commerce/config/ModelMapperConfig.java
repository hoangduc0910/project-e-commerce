package com.vti.project_e_commerce.config;

import com.vti.project_e_commerce.dto.CartItemResponseDTO;
import com.vti.project_e_commerce.dto.ProductDTO;
import com.vti.project_e_commerce.dto.UserDTO;
import com.vti.project_e_commerce.entity.CartItem;
import com.vti.project_e_commerce.entity.Product;
import com.vti.project_e_commerce.entity.User;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper() {
        ModelMapper mapper = new ModelMapper();

        // CartItem -> CartItemResponseDTO (tên field khác nhau nên khai báo thủ công)
        mapper.createTypeMap(CartItem.class, CartItemResponseDTO.class).addMappings(m -> {
            m.map(src -> src.getProduct().getId(), CartItemResponseDTO::setProductId);
            m.map(src -> src.getProduct().getName(), CartItemResponseDTO::setProductName);
            m.map(src -> src.getProduct().getPrice(), CartItemResponseDTO::setPrice);
        });

        // User -> UserDTO
        mapper.createTypeMap(User.class, UserDTO.class).addMappings(m -> {
            m.map(src -> src.getRole().getId(), UserDTO::setRoleId);
            m.map(src -> src.getRole().getName(), UserDTO::setRoleName);
        });

// Product -> ProductDTO
        mapper.createTypeMap(Product.class, ProductDTO.class).addMappings(m -> {
            m.map(src -> src.getCategory().getId(), ProductDTO::setCategoryId);
            m.map(src -> src.getCategory().getName(), ProductDTO::setCategoryName);
        });

        return mapper;

    }
}
