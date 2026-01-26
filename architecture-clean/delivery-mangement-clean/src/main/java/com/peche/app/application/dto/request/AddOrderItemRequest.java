package com.peche.app.application.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * DTO para agregar un item a una orden
 */
public record AddOrderItemRequest(

    @NotNull(message = "El ID del producto no puede ser nulo")
    Long productId,

    @NotNull(message = "La cantidad no puede ser nula")
    @Positive(message = "La cantidad debe ser mayor a cero")
    Integer quantity,

    @Size(max = 500, message = "Las observaciones no pueden exceder 500 caracteres")
    String observations
) {}

