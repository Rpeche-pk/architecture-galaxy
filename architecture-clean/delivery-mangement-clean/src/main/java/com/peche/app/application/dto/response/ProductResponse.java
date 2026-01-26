package com.peche.app.application.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * DTO de respuesta para Product
 */
public record ProductResponse(
    Long id,
    String name,
    String description,
    BigDecimal price,
    Integer stock,
    String category,
    boolean available,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

