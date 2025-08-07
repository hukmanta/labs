package com.inixindo.product_service.dto;

import java.math.BigDecimal;

public record ProductRequestDTO(String name, String description,String sku,  BigDecimal price) {

}
