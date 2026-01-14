package com.marketplace.order_service.domain.model;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class ProductSnapshot {
    private final Long productId;
    private final String name;
    private final BigDecimal price;
}
