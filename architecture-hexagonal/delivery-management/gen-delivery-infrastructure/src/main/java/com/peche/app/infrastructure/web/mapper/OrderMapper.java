package com.peche.app.infrastructure.web.mapper;

import com.peche.app.domain.entities.*;
import com.peche.app.infrastructure.web.dto.OrderResponse;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    OrderResponse toResponse(Order order);
    List<OrderResponse> toResponseList(List<Order> orders);
    OrderResponse.CustomerSummary toCustomerSummary(Customer customer);
    OrderResponse.DeliveryAddressSummary toDeliveryAddressSummary(DeliveryAddress deliveryAddress);
    OrderResponse.OrderItemResponse toOrderItemResponse(OrderItem orderItem);
    OrderResponse.ProductSummary toProductSummary(Product product);
    @AfterMapping
    default void setStatusDescription(@MappingTarget OrderResponse response, Order order) {
        if (order.getStatus() != null) {
            response.setStatus(order.getStatus().name());
            response.setStatusDescription(order.getStatus().getDescription());
        }
    }
}