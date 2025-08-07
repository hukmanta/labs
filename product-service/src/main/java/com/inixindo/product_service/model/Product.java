package com.inixindo.product_service.model;

import java.math.BigDecimal;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Builder;
import lombok.Data;

@Document("product")
@Data
@Builder
public class Product {

    @Id
    private String id;
    private String name;
    private String sku;
    private String description;
    private BigDecimal price;
}
