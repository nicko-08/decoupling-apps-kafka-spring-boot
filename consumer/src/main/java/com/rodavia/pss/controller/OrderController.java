package com.rodavia.pss.controller;

import com.rodavia.pss.entity.OrderEntity;
import com.rodavia.pss.repository.OrderRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderRepository orderRepository;

    public OrderController(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @GetMapping
    public List<OrderEntity> getAll() {
        return orderRepository.findAll();
    }
}
