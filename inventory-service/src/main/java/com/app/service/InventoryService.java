package com.app.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.app.repository.InventoryRepository;

@Service
public class InventoryService {

	@Autowired
	private InventoryRepository inventoryRepository;
	public boolean isInStock(String skuCode) {
		return inventoryRepository.findByskuCode(skuCode).isPresent();
	}

}
