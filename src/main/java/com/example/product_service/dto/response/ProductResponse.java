package com.example.product_service.dto.response;

import com.example.product_service.dto.entity.Category;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductResponse(
        UUID productId,
        String name,
        BigDecimal price,
        UUID categoryId,
        Category category
) {}
