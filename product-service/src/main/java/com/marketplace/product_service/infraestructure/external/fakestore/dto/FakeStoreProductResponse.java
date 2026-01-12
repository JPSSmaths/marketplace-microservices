package com.marketplace.product_service.infraestructure.external.fakestore.dto;

public record FakeStoreProductResponse (
    Long id,
    String title,
    String description,
    String category,
    Double price,
    String image
) {}
