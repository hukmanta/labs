package com.inixindo.product_service.dto;

import java.math.BigDecimal;

import lombok.Builder;

@Builder
public record ProductResponseDto(
     String id,
     String name,
     String sku,
     String description,
     BigDecimal price
){}
