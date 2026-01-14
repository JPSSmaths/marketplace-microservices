package com.marketplace.order_service.domain.ports.out;

import java.util.Optional;

import com.marketplace.order_service.domain.model.Order;

public interface OrderRepository {
    Order save(Order order);
    Optional<Order> findById(Long id);
}
