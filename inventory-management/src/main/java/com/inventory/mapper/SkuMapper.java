package com.inventory.mapper;

import com.inventory.dto.SkuCreateRequest;
import com.inventory.dto.SkuUpdateRequest;
import com.inventory.dto.SkuResponse;
import com.inventory.dto.SkuStatus;
import com.inventory.model.Sku;

public class SkuMapper {
    public static Sku.Status toEntityStatus(SkuStatus status) {
        if (status == null) return null;
        return Sku.Status.valueOf(status.name());
    }
    public static SkuStatus toDtoStatus(Sku.Status status) {
        if (status == null) return null;
        return SkuStatus.valueOf(status.name());
    }

    public static Sku toEntity(SkuCreateRequest dto) {
        if (dto == null) return null;
        Sku sku = new Sku();
        sku.setSkuCode(dto.getSkuCode());
        sku.setPrice(dto.getPrice());
        sku.setStockQuantity(dto.getStockQuantity());
        // product must be set in the service layer
        sku.setStatus(toEntityStatus(dto.getStatus()));
        sku.setCurrency(dto.getCurrency());
        sku.setBarcode(dto.getBarcode());
        sku.setAttributes(dto.getAttributes());
        sku.setCostPrice(dto.getCostPrice());
        sku.setWeight(dto.getWeight());
        sku.setDimensions(dto.getDimensions());
        sku.setLowStockThreshold(dto.getLowStockThreshold());
        return sku;
    }

    public static void updateEntity(Sku sku, SkuUpdateRequest dto) {
        if (sku == null || dto == null) return;
        sku.setPrice(dto.getPrice());
        sku.setStockQuantity(dto.getStockQuantity());
        sku.setStatus(toEntityStatus(dto.getStatus()));
        sku.setCurrency(dto.getCurrency());
        sku.setBarcode(dto.getBarcode());
        sku.setAttributes(dto.getAttributes());
        sku.setCostPrice(dto.getCostPrice());
        sku.setWeight(dto.getWeight());
        sku.setDimensions(dto.getDimensions());
        sku.setLowStockThreshold(dto.getLowStockThreshold());
    }

    public static SkuResponse toResponse(Sku sku) {
        if (sku == null) return null;
        SkuResponse resp = new SkuResponse();
        resp.setId(sku.getId());
        resp.setSkuCode(sku.getSkuCode());
        resp.setPrice(sku.getPrice());
        resp.setStockQuantity(sku.getStockQuantity());
        resp.setStatus(toDtoStatus(sku.getStatus()));
        resp.setProductId(sku.getProduct() != null ? sku.getProduct().getId() : null);
        resp.setCurrency(sku.getCurrency());
        resp.setBarcode(sku.getBarcode());
        resp.setAttributes(sku.getAttributes());
        resp.setCostPrice(sku.getCostPrice());
        resp.setWeight(sku.getWeight());
        resp.setDimensions(sku.getDimensions());
        resp.setLowStockThreshold(sku.getLowStockThreshold());
        resp.setCreatedAt(sku.getCreatedAt());
        resp.setUpdatedAt(sku.getUpdatedAt());
        return resp;
    }
}

