package com.marketplace.product_service.domain.model;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Product {
    private Long id;
    private String title;
    private String description;
    private String category;
    private Double price;
    private String image;
}
