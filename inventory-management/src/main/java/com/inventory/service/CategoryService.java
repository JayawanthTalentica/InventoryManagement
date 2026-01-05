package com.inventory.service;

import com.inventory.dto.CategoryCreateRequest;
import com.inventory.dto.CategoryResponse;
import com.inventory.dto.CategoryUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface CategoryService {
    CategoryResponse createCategory(CategoryCreateRequest request);

    CategoryResponse getCategoryById(UUID id);

    CategoryResponse updateCategory(UUID id, CategoryUpdateRequest request);

    void deleteCategory(UUID id);

    Page<CategoryResponse> listCategories(Pageable pageable);
}
