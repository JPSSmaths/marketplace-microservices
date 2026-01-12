package com.marketplace.product_service.rest.dto;

public record ProductResponse(
    Long id,
    String title,
    String description,
    String category,
    Double price,
    String image
) {}
