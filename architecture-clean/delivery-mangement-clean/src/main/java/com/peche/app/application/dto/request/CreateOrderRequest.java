package com.peche.app.application.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.util.List;

/**
 * DTO para crear una orden
 */
public record CreateOrderRequest(

    @NotNull(message = "El ID del cliente no puede ser nulo")
    Long customerId,

    @NotNull(message = "El ID de la dirección de entrega no puede ser nulo")
    Long deliveryAddressId,

    @NotBlank(message = "El método de pago no puede estar vacío")
    @Pattern(regexp = "EFECTIVO|TARJETA|TRANSFERENCIA|MERCADOPAGO",
             message = "Método de pago no válido. Valores permitidos: EFECTIVO, TARJETA, TRANSFERENCIA, MERCADOPAGO")
    String paymentMethod,

    @NotEmpty(message = "La orden debe tener al menos un item")
    @Valid
    List<AddOrderItemRequest> items
) {}

