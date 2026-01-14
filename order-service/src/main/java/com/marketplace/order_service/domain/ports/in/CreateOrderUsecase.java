package com.marketplace.order_service.domain.ports.in;

import org.springframework.stereotype.Component;

import com.marketplace.order_service.domain.model.Order;
import com.marketplace.order_service.domain.ports.out.OrderRepository;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class CreateOrderUsecase {
    
    private final OrderRepository orderRepository;

    public Order execute(Order order) {
        return orderRepository.save(order);
    }
}
