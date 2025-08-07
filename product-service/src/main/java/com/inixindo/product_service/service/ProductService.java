package com.inixindo.product_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.inixindo.product_service.dto.ProductRequestDTO;
import com.inixindo.product_service.dto.ProductResponseDto;
import com.inixindo.product_service.model.Product;
import com.inixindo.product_service.repository.ProductRepository;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    
    public ProductResponseDto createProduct(ProductRequestDTO productRequestDTO){
        Product p = Product.builder()
        .name(productRequestDTO.name())
        .sku(productRequestDTO.sku())
        .description(productRequestDTO.description())
        .price(productRequestDTO.price())
        .build();

        productRepository.save(p);
        log.info("product save successfully: {}", p);
        ProductResponseDto dto = ProductResponseDto.builder()
        .id(p.getId())
        .name(p.getName())
        .description(p.getDescription())
        .sku(p.getSku())
        .price(p.getPrice())
        .build();
        log.info("dto save successfully: {}",dto);
        return dto;
    }

    public List<ProductResponseDto> getAllProduct(){
        return productRepository.findAll().stream().map(
            p -> ProductResponseDto.builder()
            .id(p.getId())
            .name(p.getName())
            .sku(p.getSku())
            .description(p.getDescription())
            .price(p.getPrice())
            .build()
        ).toList();
        
    } 
}
