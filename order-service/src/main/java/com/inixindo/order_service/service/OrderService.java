package com.inixindo.order_service.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.inixindo.order_service.dto.OrderRequestDTO;
import com.inixindo.order_service.dto.OrderResponseDTO;
import com.inixindo.order_service.exception.NoAvailableStockException;
import com.inixindo.order_service.model.Order;
import com.inixindo.order_service.repository.OrderRepository;

import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class OrderService {

    private final WebClient webClient;
    private final OrderRepository orderRepository;

    public OrderResponseDTO placeOrder(OrderRequestDTO orderRequestDTO) {
        boolean transactToInventory = false;
        var isProductInStock = isInStock(orderRequestDTO.skuCode(), orderRequestDTO.quantity());
        if (isProductInStock) {
            Order order = Order.builder()
                    .orderNumber(UUID.randomUUID().toString())
                    .sku(orderRequestDTO.skuCode())
                    .quantity(orderRequestDTO.quantity())
                    .price(orderRequestDTO.price())
                    .build();
            orderRepository.save(order);
            // place order and change inventory quantity
            // return 
            transactToInventory = sendOrder(orderRequestDTO.skuCode(), orderRequestDTO.quantity());
            
        } else {
            throw new NoAvailableStockException();
        }
        return new OrderResponseDTO(orderRequestDTO.skuCode(), orderRequestDTO.quantity(), transactToInventory);
        
    }

    private boolean isInStock( String skuCode, Integer quantity) {
        var uri = "api/inventory";
        var res = webClient.get()
                        .uri(uriBuilder -> uriBuilder
                        .path(uri)
                        .queryParam("skuCode", skuCode)
                        .queryParam("quantity", quantity)
                        .build())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();
        return res != null && res.booleanValue();
    }

    private final boolean sendOrder(String skuCode, Integer quantity){
        var uri = "/api/inventory";
        OrderResponseDTO res = webClient.post()
                        .uri(uriBuilder -> uriBuilder
                        .path(uri)
                        .queryParam("skuCode", skuCode)
                        .queryParam("quantity", quantity)
                        .build())
                .retrieve()
                .bodyToMono(OrderResponseDTO.class)
                .block();
        return false;
    }
}
