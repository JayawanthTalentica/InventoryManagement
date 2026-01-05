package com.inventory.service;

import com.inventory.dto.ProductCreateRequest;
import com.inventory.dto.ProductUpdateRequest;
import com.inventory.dto.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.UUID;

public interface ProductService {
    ProductResponse createProduct(ProductCreateRequest request);
    ProductResponse getProductById(UUID id);
    ProductResponse updateProduct(UUID id, ProductUpdateRequest request);
    void deleteProduct(UUID id);
    Page<ProductResponse> listProducts(String name, UUID categoryId, Pageable pageable);
}

