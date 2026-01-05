package com.inventory.repository;

import com.inventory.model.Product;
import com.inventory.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.UUID;

public interface ProductRepository extends JpaRepository<Product, UUID> {
    // Find all by status (excluding DELETED), paginated and sorted
    Page<Product> findAllByStatusNot(Product.Status status, Pageable pageable);

    // Search by name (case-insensitive, partial match), filter by status, paginated
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')) AND p.status <> :status")
    Page<Product> searchByNameAndStatusNot(@Param("name") String name, @Param("status") Product.Status status, Pageable pageable);

    // Filter by categoryId, status, paginated
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND p.status <> :status")
    Page<Product> findByCategoryIdAndStatusNot(@Param("categoryId") UUID categoryId, @Param("status") Product.Status status, Pageable pageable);

    // Combined: search by name, filter by categoryId, status, paginated
    @Query("SELECT p FROM Product p WHERE p.category.id = :categoryId AND LOWER(p.name) LIKE LOWER(CONCAT('%', :name, '%')) AND p.status <> :status")
    Page<Product> searchByNameAndCategoryIdAndStatusNot(@Param("name") String name, @Param("categoryId") UUID categoryId, @Param("status") Product.Status status, Pageable pageable);
}

