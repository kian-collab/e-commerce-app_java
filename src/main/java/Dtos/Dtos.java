package com.ecommerce.dto;

import lombok.*;
import java.math.BigDecimal;

/**
 * BUSINESS TIER — Data Transfer Objects
 * These separate internal model from external API contracts.
 */

// ---- Product DTO ----
@Data @NoArgsConstructor @AllArgsConstructor @Builder
class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private String imageUrl;
    private String categoryName;
    private boolean inStock;
}

// ---- Request DTO for creating/updating a product ----
@Data @NoArgsConstructor @AllArgsConstructor
class ProductRequest {
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private String imageUrl;
    private Long categoryId;
}

// ---- Order Item request (used when placing an order) ----
@Data @NoArgsConstructor @AllArgsConstructor
class OrderItemRequest {
    private Long productId;
    private Integer quantity;
}

