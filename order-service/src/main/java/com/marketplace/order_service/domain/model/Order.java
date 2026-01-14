package com.marketplace.order_service.domain.model;

import java.math.BigDecimal;
import java.util.List;

import com.marketplace.order_service.domain.enums.OrderStatus;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Order {
    private final Long id;
    private final List<OrderItem> items;
    private final BigDecimal total;
    private final OrderStatus status;

    public BigDecimal calculateTotal(){
        return this.items.stream()
                .map(OrderItem::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
