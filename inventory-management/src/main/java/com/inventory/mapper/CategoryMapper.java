package com.inventory.mapper;

import com.inventory.dto.CategoryCreateRequest;
import com.inventory.dto.CategoryUpdateRequest;
import com.inventory.dto.CategoryResponse;
import com.inventory.dto.CategoryStatus;
import com.inventory.model.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {
    // Map DTO-level enum to entity enum
    public static Category.Status toEntityStatus(CategoryStatus status) {
        if (status == null) return null;
        return Category.Status.valueOf(status.name());
    }
    public static CategoryStatus toDtoStatus(Category.Status status) {
        if (status == null) return null;
        return CategoryStatus.valueOf(status.name());
    }

    public static Category toEntity(CategoryCreateRequest dto) {
        if (dto == null) return null;
        Category category = new Category();
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setStatus(toEntityStatus(dto.getStatus()));
        return category;
    }

    public static void updateEntity(Category category, CategoryUpdateRequest dto) {
        if (category == null || dto == null) return;
        category.setName(dto.getName());
        category.setDescription(dto.getDescription());
        category.setStatus(toEntityStatus(dto.getStatus()));
    }

    public CategoryResponse toResponse(Category category) {
        if (category == null) return null;
        CategoryResponse resp = new CategoryResponse();
        resp.setId(category.getId());
        resp.setName(category.getName());
        resp.setDescription(category.getDescription());
        resp.setStatus(toDtoStatus(category.getStatus()));
        resp.setCreatedAt(category.getCreatedAt());
        resp.setUpdatedAt(category.getUpdatedAt());
        return resp;
    }
}
