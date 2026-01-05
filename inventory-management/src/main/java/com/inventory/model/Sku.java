package com.inventory.model;

import jakarta.persistence.*;
import java.util.UUID;
import java.time.LocalDateTime;
import java.math.BigDecimal;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Entity
@Table(name = "skus",
    uniqueConstraints = {
        @UniqueConstraint(columnNames = "sku_code")
    },
    indexes = {
        @Index(name = "idx_sku_product_id", columnList = "product_id")
    }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sku {
    public enum Status {
        ACTIVE,
        INACTIVE,
        DISCONTINUED,
        DELETED
    }

    @Id
    @GeneratedValue
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "sku_code", nullable = false, unique = true, length = 100)
    private String skuCode;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(precision = 10, scale = 2)
    private BigDecimal costPrice;

    @Column(nullable = false)
    private Integer stockQuantity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Optional fields
    @Column(length = 3)
    private String currency;

    @Column(length = 100)
    private String barcode;

    @Column(columnDefinition = "TEXT")
    private String attributes; // JSON as String

    private Double weight;
    private String dimensions;
    private Integer lowStockThreshold;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;
}
