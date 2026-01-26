package com.peche.app.application.dto.response;

import com.peche.app.domain.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de respuesta para Order
 */
public record OrderResponse(
    Long id,
    CustomerResponse customer,
    DeliveryAddressResponse deliveryAddress,
    List<OrderItemResponse> items,
    OrderStatus status,
    String statusDescription,
    BigDecimal totalAmount,
    BigDecimal deliveryFee,
    String paymentMethod,
    LocalDateTime orderDate,
    LocalDateTime deliveryDate,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

