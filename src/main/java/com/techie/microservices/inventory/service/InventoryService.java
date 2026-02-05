package com.techie.microservices.inventory.service;

import com.techie.microservices.inventory.model.Inventory;
import com.techie.microservices.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final InventoryRepository inventoryRepository;

    public boolean isInStock(String skuCode, int requestedQuantity) {

        return inventoryRepository.findBySkuCode(skuCode)
                .map(inventory -> inventory.getQuantity() >= requestedQuantity)
                .orElse(false);
    }

    @Transactional
    public void reduceInventory(String skuCode, Integer quantity) {
        log.info("Reducing inventory for skuCode: {} by quantity: {}", skuCode, quantity);

        Inventory inventory = inventoryRepository.findBySkuCode(skuCode)
                .orElseThrow(() -> new RuntimeException("Product not found: " + skuCode));

        if (inventory.getQuantity() < quantity) {
            throw new RuntimeException(
                    String.format("Insufficient inventory for SKU: %s. Available: %d, Required: %d",
                            skuCode, inventory.getQuantity(), quantity)
            );
        }

        inventory.setQuantity(inventory.getQuantity() - quantity);
        inventoryRepository.save(inventory);

        log.info("✅ Inventory reduced. SKU: {}, New Quantity: {}",
                skuCode, inventory.getQuantity());
    }
}

