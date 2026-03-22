package com.example.product_service.dto.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class Product {
  private UUID productId;
  private String name;
  private BigDecimal price;
  private UUID categoryId;
  private LocalDateTime createdAt;
  private LocalDateTime updatedAt;
}
