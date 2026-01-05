package com.inventory.repository;

import com.inventory.model.Sku;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface SkuRepository extends JpaRepository<Sku, UUID> {
    // Find by ID, excluding a given status (e.g., DELETED)
    @Query("SELECT s FROM Sku s WHERE s.id = :id AND s.status <> :status")
    Optional<Sku> findByIdAndStatusNot(@Param("id") UUID id, @Param("status") Sku.Status status);

    // Find all by productId, excluding a given status (paginated)
    @Query("SELECT s FROM Sku s WHERE s.product.id = :productId AND s.status <> :status")
    Page<Sku> findByProductIdAndStatusNot(@Param("productId") UUID productId, @Param("status") Sku.Status status, Pageable pageable);

    // Uniqueness check for skuCode, excluding a given status
    @Query("SELECT COUNT(s) > 0 FROM Sku s WHERE s.skuCode = :skuCode AND s.status <> :status")
    boolean existsBySkuCodeAndStatusNot(@Param("skuCode") String skuCode, @Param("status") Sku.Status status);

    // Find by skuCode, excluding a given status
    @Query("SELECT s FROM Sku s WHERE s.skuCode = :skuCode AND s.status <> :status")
    Optional<Sku> findBySkuCodeAndStatusNot(@Param("skuCode") String skuCode, @Param("status") Sku.Status status);
}

