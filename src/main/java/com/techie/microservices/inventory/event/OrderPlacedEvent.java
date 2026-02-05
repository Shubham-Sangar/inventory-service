package com.techie.microservices.inventory.event;

import java.math.BigDecimal;
import java.time.ZonedDateTime;

public record OrderPlacedEvent(
        Long orderId,
        String orderNumber,
        String skuCode,
        BigDecimal price,
        Integer quantity
) {}
