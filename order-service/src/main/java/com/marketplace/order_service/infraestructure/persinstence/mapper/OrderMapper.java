package com.marketplace.order_service.infraestructure.persinstence.mapper;

import org.mapstruct.Mapper;

import com.marketplace.order_service.domain.model.Order;
import com.marketplace.order_service.infraestructure.persinstence.entity.OrderEntity;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    Order toDomain(OrderEntity orderEntity);
    OrderEntity toEntity(Order order);
}
