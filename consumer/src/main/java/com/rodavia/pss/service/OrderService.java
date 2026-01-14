package com.rodavia.pss.service;

import com.rodavia.pss.entity.OrderEntity;
import com.rodavia.pss.entity.OrderItemEntity;
import com.rodavia.pss.payload.Order;
import com.rodavia.pss.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional
    public void saveOrder(Order order) {

        OrderEntity entity = new OrderEntity();
        entity.setCustomerName(order.getCustomerName());
        entity.setStatus("COMPLETED");
        entity.setCreatedAt(LocalDateTime.now());

        order.getItems().forEach(item -> {
            OrderItemEntity itemEntity = new OrderItemEntity();
            itemEntity.setProductId(item.getProductId());
            itemEntity.setProductName(item.getProductName());
            itemEntity.setQuantity(item.getQuantity());
            itemEntity.setPrice(item.getPrice());
            itemEntity.setOrder(entity);

            entity.getItems().add(itemEntity);
        });

        orderRepository.save(entity);
    }
}
