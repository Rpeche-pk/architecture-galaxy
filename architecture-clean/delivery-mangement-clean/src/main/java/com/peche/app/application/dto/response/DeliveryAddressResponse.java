package com.peche.app.application.dto.response;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para DeliveryAddress
 */
public record DeliveryAddressResponse(
    Long id,
    Long customerId,
    String street,
    String number,
    String complement,
    String neighborhood,
    String city,
    String state,
    String zipCode,
    String reference,
    String fullAddress,
    boolean defaultAddress,
    boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

