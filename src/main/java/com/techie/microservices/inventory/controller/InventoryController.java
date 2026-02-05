package com.techie.microservices.inventory.controller;

import com.techie.microservices.inventory.service.InventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
@Tag(name = "Inventory API", description = "Inventory availability APIs")
public class InventoryController {

    private final InventoryService inventoryService;

    @GetMapping("/isInStock")
    @Operation(summary = "Check product stock")
    public boolean isInStock(
            @RequestParam String skuCode,
            @RequestParam Integer quantity
    ) {
        return inventoryService.isInStock(skuCode, quantity);
    }
}

