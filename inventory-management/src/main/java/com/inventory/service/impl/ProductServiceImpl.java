package com.inventory.service.impl;

import com.inventory.dto.*;
import com.inventory.mapper.ProductMapper;
import com.inventory.model.Category;
import com.inventory.model.Product;
import com.inventory.repository.CategoryRepository;
import com.inventory.repository.ProductRepository;
import com.inventory.service.ProductService;
import com.inventory.util.PaginationHelper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Arrays;
import java.util.Optional;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public ProductServiceImpl(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public ProductResponse createProduct(ProductCreateRequest request) {
        Category category = categoryRepository.findById(request.getCategoryId())
            .filter(cat -> cat.getStatus() != Category.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Category not found or deleted"));
        Product product = ProductMapper.toEntity(request);
        product.setCategory(category);
        Product saved = productRepository.save(product);
        return ProductMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(UUID id) {
        Product product = productRepository.findById(id)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        return ProductMapper.toResponse(product);
    }

    @Override
    @Transactional
    public ProductResponse updateProduct(UUID id, ProductUpdateRequest request) {
        Product product = productRepository.findById(id)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        Category category = categoryRepository.findById(request.getCategoryId())
            .filter(cat -> cat.getStatus() != Category.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Category not found or deleted"));
        ProductMapper.updateEntity(product, request);
        product.setCategory(category);
        Product saved = productRepository.save(product);
        return ProductMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteProduct(UUID id) {
        Product product = productRepository.findById(id)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        product.setStatus(Product.Status.DELETED);
        productRepository.save(product);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponse> listProducts(String name, UUID categoryId, Pageable pageable) {
        // Validate and create pageable using PaginationHelper
        Pageable safePageable = pageable;
        if (pageable == null) {
            safePageable = PaginationHelper.createPageRequest(
                0, PaginationHelper.DEFAULT_PAGE_SIZE, null, null,
                Arrays.asList("name", "createdAt"), "createdAt", "desc"
            );
        } else if (pageable.getPageSize() > PaginationHelper.MAX_PAGE_SIZE) {
            throw new IllegalArgumentException("pageSize must not exceed " + PaginationHelper.MAX_PAGE_SIZE);
        }
        Product.Status notStatus = Product.Status.DELETED;
        if (name != null && !name.isEmpty() && categoryId != null) {
            return productRepository.searchByNameAndCategoryIdAndStatusNot(name, categoryId, notStatus, safePageable)
                .map(ProductMapper::toResponse);
        } else if (name != null && !name.isEmpty()) {
            return productRepository.searchByNameAndStatusNot(name, notStatus, safePageable)
                .map(ProductMapper::toResponse);
        } else if (categoryId != null) {
            return productRepository.findByCategoryIdAndStatusNot(categoryId, notStatus, safePageable)
                .map(ProductMapper::toResponse);
        } else {
            return productRepository.findAllByStatusNot(notStatus, safePageable)
                .map(ProductMapper::toResponse);
        }
    }
}
