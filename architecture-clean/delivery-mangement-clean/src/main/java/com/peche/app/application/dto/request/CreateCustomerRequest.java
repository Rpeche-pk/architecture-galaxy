package com.peche.app.application.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO para crear un nuevo cliente
 */
public record CreateCustomerRequest(

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
    String name,

    @NotBlank(message = "El email no puede estar vacío")
    @Email(message = "El formato del email no es válido")
    String email,

    @NotBlank(message = "El teléfono no puede estar vacío")
    @Size(min = 9, max = 15, message = "El teléfono debe tener entre 9 y 15 dígitos")
    String phone
) {}

