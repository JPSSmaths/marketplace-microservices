package com.marketplace.order_service.infraestructure.rest.dto;

import java.math.BigDecimal;

public record ProductResponse(
    Long productId,
    String name,
    BigDecimal price
){}
