package com.rodavia.pss.entity;

import lombok.Data;
import javax.persistence.*;

@Entity
@Table(name = "inventory")
@Data
public class InventoryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private Long productId;

    private String productName;
    private int stockQuantity;
}
