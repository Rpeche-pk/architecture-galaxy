package com.peche.app.application.dto.response;

import java.time.LocalDateTime;

/**
 * DTO de respuesta para Customer
 */
public record CustomerResponse(
    Long id,
    String name,
    String email,
    String phone,
    boolean active,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}

