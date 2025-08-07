package com.example.inventory_service.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.inventory_service.dto.InventoryResponseDTO;
import com.example.inventory_service.repository.InventoryRepository;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    private final KafkaTemplate<Object, Object> template;
    private final InventoryRepository inventoryRepository;
    public InventoryResponseDTO isInStock(String skuCode, Integer quantity){
        log.info("Start request skuCode {}, quantity {}, skuCode, Quantity");
        boolean isInStock = inventoryRepository.existsBySkuCodeAndQuantityIsGreaterThanEqual(skuCode, quantity);
        log.info("End --> Product with skuCode {} and Quantiry {} , is in stock {}", skuCode, quantity, isInStock);
        var inventoryResponseDTO= new InventoryResponseDTO(skuCode, quantity, isInStock);
        template.send("topic1", inventoryResponseDTO);
        return inventoryResponseDTO;
    }
}


// query -> select skuCode from t_inventory where exist 
    // (select integer from t_inventory where skuCode = xSKuCOde and xQuantity >= quantity)
