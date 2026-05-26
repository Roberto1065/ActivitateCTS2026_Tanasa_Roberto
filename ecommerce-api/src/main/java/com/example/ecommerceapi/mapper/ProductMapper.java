package com.example.ecommerceapi.mapper;

import com.example.ecommerceapi.dto.ProductResponse;
import com.example.ecommerceapi.model.Product;

public class ProductMapper {

    public static ProductResponse toResponse(Product product) {
        ProductResponse dto = new ProductResponse();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setDescription(product.getDescription());
        dto.setPrice(product.getPrice());
        dto.setStock(product.getStock());
        return dto;
    }
}
