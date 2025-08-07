package com.example.inventory_service.dto;

public record InventoryResponseDTO(
    String skuCode,
    Integer quantity,
    boolean isInStock
) {

}
