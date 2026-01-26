package com.peche.app.application.dto.response;

import java.math.BigDecimal;

/**
 * DTO de respuesta para OrderItem
 */
public record OrderItemResponse(
    Long id,
    ProductResponse product,
    Integer quantity,
    BigDecimal unitPrice,
    BigDecimal subtotal,
    String observations
) {}

