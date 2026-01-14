package com.rodavia.pss.kafka;

import com.rodavia.pss.payload.Order;
import com.rodavia.pss.service.InventoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class InventoryKafkaConsumer {

    private static final Logger LOGGER = LoggerFactory.getLogger(InventoryKafkaConsumer.class);
    private final InventoryService inventoryService;

    public InventoryKafkaConsumer(InventoryService inventoryService) {
        this.inventoryService = inventoryService;
    }

    @KafkaListener(topics = "pss_order", groupId = "inventoryGroup")
    public void consume(Order order) {
        try {
            LOGGER.info("Inventory consumer received order: {}", order.getId());
            inventoryService.updateInventory(order);
        } catch (Exception e) {
            LOGGER.error("Failed to update inventory for order {}: {}", order.getId(), e.getMessage(), e);
        }
    }
}
