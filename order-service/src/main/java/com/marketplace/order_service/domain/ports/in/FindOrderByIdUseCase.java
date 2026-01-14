package com.marketplace.order_service.domain.ports.in;

import org.springframework.stereotype.Component;

import com.marketplace.order_service.domain.exceptions.OrderNotFoundExcepetion;
import com.marketplace.order_service.domain.model.Order;
import com.marketplace.order_service.domain.ports.out.OrderRepository;

import lombok.AllArgsConstructor;

@Component
@AllArgsConstructor
public class FindOrderByIdUseCase {
    
    private final OrderRepository orderRepository;

    public Order execute(Long id) {
        return orderRepository.findById(id)
            .orElseThrow(() -> new OrderNotFoundExcepetion(id));
    }
}
