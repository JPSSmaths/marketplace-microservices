package com.marketplace.order_service.domain.exceptions;

public class OrderNotFoundExcepetion extends RuntimeException {
    public OrderNotFoundExcepetion(Long orderId) {
        super("Order with ID " + orderId + " not found.");
    }
    
}
