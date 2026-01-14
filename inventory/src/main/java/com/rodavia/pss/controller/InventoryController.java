package com.rodavia.pss.controller;

import com.rodavia.pss.entity.InventoryEntity;
import com.rodavia.pss.repository.InventoryRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final InventoryRepository inventoryRepository;

    public InventoryController(InventoryRepository inventoryRepository) {
        this.inventoryRepository = inventoryRepository;
    }

    @GetMapping
    public List<InventoryEntity> getAll() {
        return inventoryRepository.findAll();
    }

    @PostMapping
    public ResponseEntity<InventoryEntity> create(@RequestBody InventoryEntity inventory) {
        return ResponseEntity.ok(inventoryRepository.save(inventory));
    }

    @GetMapping("/{productId}")
    public ResponseEntity<InventoryEntity> get(@PathVariable Long productId) {
        return inventoryRepository.findByProductId(productId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
