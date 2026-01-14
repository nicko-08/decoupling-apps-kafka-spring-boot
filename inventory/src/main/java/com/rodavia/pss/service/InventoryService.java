package com.rodavia.pss.service;

import com.rodavia.pss.payload.Order;
import com.rodavia.pss.repository.InventoryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class InventoryService {

    private static final Logger LOGGER = LoggerFactory.getLogger(InventoryService.class);
    private final InventoryRepository inventoryRepository;

    public InventoryService(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @Transactional
    public void updateInventory(Order order) {
        order.getItems().forEach(item -> {
            inventoryRepository.findByProductId(item.getProductId()).ifPresentOrElse(
                    inventory -> {
                        if (inventory.getStockQuantity() < item.getQuantity()) {
                            LOGGER.warn("Insufficient stock for product {}: requested {}, available {}",
                                    item.getProductId(), item.getQuantity(), inventory.getStockQuantity());
                            return;
                        }
                        int newStock = inventory.getStockQuantity() - item.getQuantity();
                        inventory.setStockQuantity(newStock);
                        inventoryRepository.save(inventory);
                        LOGGER.info("Updated inventory for product {}: {} units remaining",
                                item.getProductId(), inventory.getStockQuantity());
                    },
                    () -> LOGGER.warn("Product {} not found in inventory", item.getProductId())
            );
        });
    }
}
