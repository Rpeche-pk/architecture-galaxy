package com.peche.app.application.mapper;

import com.peche.app.application.dto.response.OrderItemResponse;
import com.peche.app.application.dto.response.OrderResponse;
import com.peche.app.domain.entity.Order;
import com.peche.app.domain.entity.OrderItem;

import java.util.List;

/**
 * Mapper para Order con métodos default
 * Aplica Dependency Inversion Principle mediante composición
 */
public interface OrderMapper {

    // Métodos para ser inyectados por implementación
    CustomerMapper getCustomerMapper();
    DeliveryAddressMapper getDeliveryAddressMapper();
    ProductMapper getProductMapper();

    /**
     * Convierte OrderItem a DTO de respuesta
     */
    default OrderItemResponse toItemResponse(OrderItem item) {
        if (item == null) {
            return null;
        }

        return new OrderItemResponse(
            item.getId(),
            getProductMapper().toResponse(item.getProduct()),
            item.getQuantity(),
            item.getUnitPrice().getAmount(),
            item.getSubtotal().getAmount(),
            item.getObservations()
        );
    }

    /**
     * Convierte lista de OrderItem a lista de DTOs
     */
    default List<OrderItemResponse> toItemResponseList(List<OrderItem> items) {
        if (items == null) {
            return List.of();
        }
        return items.stream()
            .map(this::toItemResponse)
            .toList();
    }

    /**
     * Convierte entidad Order a DTO de respuesta
     */
    default OrderResponse toResponse(Order order) {
        if (order == null) {
            return null;
        }

        return new OrderResponse(
            order.getId(),
            getCustomerMapper().toResponse(order.getCustomer()),
            getDeliveryAddressMapper().toResponse(order.getDeliveryAddress()),
            toItemResponseList(order.getItems()),
            order.getStatus(),
            order.getStatus().getDescription(),
            order.getTotalAmount().getAmount(),
            order.getDeliveryFee().getAmount(),
            order.getPaymentMethod(),
            order.getOrderDate(),
            order.getDeliveryDate(),
            order.getCreatedAt(),
            order.getUpdatedAt()
        );
    }

    /**
     * Convierte lista de órdenes a lista de DTOs
     */
    default List<OrderResponse> toResponseList(List<Order> orders) {
        if (orders == null) {
            return List.of();
        }
        return orders.stream()
            .map(this::toResponse)
            .toList();
    }
}

