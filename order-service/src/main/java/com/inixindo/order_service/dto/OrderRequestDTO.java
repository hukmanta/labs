package com.inixindo.order_service.dto;

import java.math.BigDecimal;

public record OrderRequestDTO(
    String skuCode,
    Integer quantity,
    BigDecimal price
) {

}
