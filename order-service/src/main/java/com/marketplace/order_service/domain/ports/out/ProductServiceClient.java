package com.marketplace.order_service.domain.ports.out;

import com.marketplace.order_service.domain.model.ProductSnapshot;

public interface ProductServiceClient {
    ProductSnapshot findProductById(Long productId);
}
