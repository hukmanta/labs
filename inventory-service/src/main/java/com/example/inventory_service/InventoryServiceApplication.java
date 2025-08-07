package com.example.inventory_service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.inventory_service.model.Inventory;
import com.example.inventory_service.repository.InventoryRepository;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@Slf4j
public class InventoryServiceApplication implements ApplicationRunner{
	@Autowired
	private InventoryRepository inventoryRepository;

	public static void main(String[] args) {
		SpringApplication.run(InventoryServiceApplication.class, args);
	}

    @Override
	public void run(ApplicationArguments args) throws Exception {
		// TODO Auto-generated method stub
		Inventory i = Inventory.builder()
			.skuCode("IPhone 15")
			.quantity(10)
			.build();
		inventoryRepository.save(i);
		log.info("Inventory add {}", i);
	}
}
