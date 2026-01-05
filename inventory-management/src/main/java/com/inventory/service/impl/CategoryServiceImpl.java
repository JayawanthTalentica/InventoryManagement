package com.inventory.service.impl;

import com.inventory.dto.CategoryCreateRequest;
import com.inventory.dto.CategoryResponse;
import com.inventory.dto.CategoryUpdateRequest;
import com.inventory.mapper.CategoryMapper;
import com.inventory.model.Category;
import com.inventory.repository.CategoryRepository;
import com.inventory.service.CategoryService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    public CategoryServiceImpl(CategoryRepository categoryRepository, CategoryMapper categoryMapper) {
        this.categoryRepository = categoryRepository;
        this.categoryMapper = categoryMapper;
    }

    @Override
    public CategoryResponse createCategory(CategoryCreateRequest request) {
        boolean exists = categoryRepository.findAll().stream()
                .anyMatch(cat -> cat.getName().equalsIgnoreCase(request.getName()) && cat.getStatus() != Category.Status.DELETED);
        if (exists) {
            throw new IllegalArgumentException("Category name already exists");
        }
        Category category = categoryMapper.toEntity(request);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public CategoryResponse getCategoryById(UUID id) {
        Category category = categoryRepository.findById(id)
                .filter(cat -> cat.getStatus() != Category.Status.DELETED)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    @Override
    public CategoryResponse updateCategory(UUID id, CategoryUpdateRequest request) {
        Category category = categoryRepository.findById(id)
                .filter(cat -> cat.getStatus() != Category.Status.DELETED)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        boolean exists = categoryRepository.findAll().stream()
                .anyMatch(cat -> cat.getName().equalsIgnoreCase(request.getName()) && !cat.getId().equals(id) && cat.getStatus() != Category.Status.DELETED);
        if (exists) {
            throw new IllegalArgumentException("Category name already exists");
        }
        categoryMapper.updateEntity(category, request);
        Category saved = categoryRepository.save(category);
        return categoryMapper.toResponse(saved);
    }

    @Override
    public void deleteCategory(UUID id) {
        Category category = categoryRepository.findById(id)
                .filter(cat -> cat.getStatus() != Category.Status.DELETED)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        category.setStatus(Category.Status.DELETED);
        categoryRepository.save(category);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CategoryResponse> listCategories(Pageable pageable) {
        return categoryRepository.findAllByStatusNot(Category.Status.DELETED, pageable)
                .map(categoryMapper::toResponse);
    }
}
