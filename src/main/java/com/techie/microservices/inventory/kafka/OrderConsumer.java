package com.techie.microservices.inventory.kafka;

import com.techie.microservices.inventory.event.OrderPlacedEvent;
import com.techie.microservices.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrderConsumer {

    private final InventoryService inventoryService;

    @KafkaListener(
            topics = "order-events",  // ✅ Fixed: matches producer topic
            groupId = "inventory-group"
    )
    public void consume(OrderPlacedEvent event) {
        log.info("📦 Order Event Received: OrderNumber={}, SKU={}, Quantity={}",
                event.orderNumber(), event.skuCode(), event.quantity());

        try {
            // Reduce inventory after order is placed
            inventoryService.reduceInventory(event.skuCode(), event.quantity());
            log.info("✅ Inventory reduced successfully for SKU: {}", event.skuCode());
        } catch (Exception e) {
            log.error("❌ Failed to reduce inventory for SKU: {}. Error: {}",
                    event.skuCode(), e.getMessage());
            // TODO: Implement compensation logic or dead letter queue
        }
    }
}