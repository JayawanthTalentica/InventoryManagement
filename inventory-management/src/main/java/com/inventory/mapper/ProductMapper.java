package com.inventory.mapper;

import com.inventory.dto.ProductCreateRequest;
import com.inventory.dto.ProductUpdateRequest;
import com.inventory.dto.ProductResponse;
import com.inventory.dto.ProductStatus;
import com.inventory.model.Product;

public class ProductMapper {
    // Map DTO-level enum to entity enum
    public static Product.Status toEntityStatus(ProductStatus status) {
        if (status == null) return null;
        return Product.Status.valueOf(status.name());
    }
    public static ProductStatus toDtoStatus(Product.Status status) {
        if (status == null) return null;
        return ProductStatus.valueOf(status.name());
    }

    public static Product toEntity(ProductCreateRequest dto) {
        if (dto == null) return null;
        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        // category must be set in the service layer
        product.setStatus(toEntityStatus(dto.getStatus()));
        return product;
    }

    public static void updateEntity(Product product, ProductUpdateRequest dto) {
        if (product == null || dto == null) return;
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        // category must be set in the service layer
        product.setStatus(toEntityStatus(dto.getStatus()));
    }

    public static ProductResponse toResponse(Product product) {
        if (product == null) return null;
        ProductResponse resp = new ProductResponse();
        resp.setId(product.getId());
        resp.setName(product.getName());
        resp.setDescription(product.getDescription());
        resp.setCategoryId(product.getCategory() != null ? product.getCategory().getId() : null);
        resp.setStatus(toDtoStatus(product.getStatus()));
        resp.setCreatedAt(product.getCreatedAt());
        resp.setUpdatedAt(product.getUpdatedAt());
        return resp;
    }
}
