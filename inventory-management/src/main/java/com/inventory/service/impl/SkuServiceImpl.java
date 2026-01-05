package com.inventory.service.impl;

import com.inventory.dto.*;
import com.inventory.mapper.SkuMapper;
import com.inventory.model.Product;
import com.inventory.model.Sku;
import com.inventory.repository.ProductRepository;
import com.inventory.repository.SkuRepository;
import com.inventory.service.SkuService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class SkuServiceImpl implements SkuService {
    private final SkuRepository skuRepository;
    private final ProductRepository productRepository;

    public SkuServiceImpl(SkuRepository skuRepository, ProductRepository productRepository) {
        this.skuRepository = skuRepository;
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public SkuResponse createSku(UUID productId, SkuCreateRequest request) {
        // Check for duplicate skuCode (not DELETED)
        boolean exists = skuRepository.existsBySkuCodeAndStatusNot(request.getSkuCode(), Sku.Status.DELETED);
        if (exists) {
            throw new IllegalArgumentException("SKU code already exists");
        }
        Product product = productRepository.findById(productId)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found or deleted"));
        Sku sku = SkuMapper.toEntity(request);
        sku.setProduct(product);
        Sku saved = skuRepository.save(sku);
        return SkuMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SkuResponse> listSkus(UUID productId, Pageable pageable) {
        return skuRepository.findByProductIdAndStatusNot(productId, Sku.Status.DELETED, pageable)
            .map(SkuMapper::toResponse);
    }

    @Override
    @Transactional
    public SkuResponse updateSku(UUID productId, UUID skuId, SkuUpdateRequest request) {
        Product product = productRepository.findById(productId)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found or deleted"));
        Sku sku = skuRepository.findByIdAndStatusNot(skuId, Sku.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("SKU not found"));
        if (!sku.getProduct().getId().equals(productId)) {
            throw new IllegalArgumentException("SKU does not belong to the specified product");
        }
        SkuMapper.updateEntity(sku, request);
        Sku saved = skuRepository.save(sku);
        return SkuMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteSku(UUID productId, UUID skuId) {
        Product product = productRepository.findById(productId)
            .filter(prod -> prod.getStatus() != Product.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("Product not found or deleted"));
        Sku sku = skuRepository.findByIdAndStatusNot(skuId, Sku.Status.DELETED)
            .orElseThrow(() -> new IllegalArgumentException("SKU not found"));
        if (!sku.getProduct().getId().equals(productId)) {
            throw new IllegalArgumentException("SKU does not belong to the specified product");
        }
        sku.setStatus(Sku.Status.DELETED);
        skuRepository.save(sku);
    }
}
