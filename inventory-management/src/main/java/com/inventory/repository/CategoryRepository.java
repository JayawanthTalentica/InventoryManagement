package com.inventory.repository;

import com.inventory.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {
    // Find by ID, excluding a given status (e.g., DELETED)
    @Query("SELECT c FROM Category c WHERE c.id = :id AND c.status <> :status")
    Optional<Category> findByIdAndStatusNot(@Param("id") UUID id, @Param("status") Category.Status status);

    // Find all, excluding a given status (e.g., DELETED), paginated
    Page<Category> findAllByStatusNot(Category.Status status, Pageable pageable);

    // Uniqueness check for name, excluding a given status (e.g., DELETED)
    @Query("SELECT COUNT(c) > 0 FROM Category c WHERE LOWER(c.name) = LOWER(:name) AND c.status <> :status")
    boolean existsByNameIgnoreCaseAndStatusNot(@Param("name") String name, @Param("status") Category.Status status);

    // For service layer: find by name (case-insensitive, not deleted)
    @Query("SELECT c FROM Category c WHERE LOWER(c.name) = LOWER(:name) AND c.status <> :status")
    Optional<Category> findByNameIgnoreCaseAndStatusNot(@Param("name") String name, @Param("status") Category.Status status);
}
