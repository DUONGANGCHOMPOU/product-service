package com.example.product_service.dto.request;

import java.math.BigDecimal;
import java.util.UUID;

public record ProductRequest(
   String name,
   BigDecimal price,
   UUID categoryId
) {}
