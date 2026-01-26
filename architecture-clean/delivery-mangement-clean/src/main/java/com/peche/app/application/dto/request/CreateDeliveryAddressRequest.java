package com.peche.app.application.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear una dirección de entrega
 */
public record CreateDeliveryAddressRequest(

    @NotNull(message = "El ID del cliente no puede ser nulo")
    Long customerId,

    @NotBlank(message = "La calle no puede estar vacía")
    @Size(max = 200, message = "La calle no puede exceder 200 caracteres")
    String street,

    @NotBlank(message = "El número no puede estar vacío")
    @Size(max = 20, message = "El número no puede exceder 20 caracteres")
    String number,

    @Size(max = 100, message = "El complemento no puede exceder 100 caracteres")
    String complement,

    @NotBlank(message = "El barrio no puede estar vacío")
    @Size(max = 100, message = "El barrio no puede exceder 100 caracteres")
    String neighborhood,

    @NotBlank(message = "La ciudad no puede estar vacía")
    @Size(max = 100, message = "La ciudad no puede exceder 100 caracteres")
    String city,

    @NotBlank(message = "El estado no puede estar vacío")
    @Size(min = 2, max = 2, message = "El estado debe tener 2 caracteres")
    String state,

    @NotBlank(message = "El código postal no puede estar vacío")
    @Size(min = 8, max = 8, message = "El código postal debe tener 8 dígitos")
    String zipCode,

    @Size(max = 200, message = "La referencia no puede exceder 200 caracteres")
    String reference
) {}

