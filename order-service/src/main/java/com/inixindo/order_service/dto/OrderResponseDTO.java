package com.inixindo.order_service.dto;

public record OrderResponseDTO(
String skuCode,
Integer quantity,    
boolean isInStock
) {


}
