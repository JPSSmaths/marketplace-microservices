package com.marketplace.order_service.domain.model;

import java.math.BigDecimal;
import java.util.List;

import com.marketplace.order_service.domain.model.enums.OrderStatus;

public class Order {
    private Long id;
    private List<OrderItem> items;
    private BigDecimal total;
    private OrderStatus status;

    public BigDecimal calculateTotal(){
        return this.items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
