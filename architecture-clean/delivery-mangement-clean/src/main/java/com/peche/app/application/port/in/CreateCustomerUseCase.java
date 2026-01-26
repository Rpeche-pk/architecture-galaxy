package com.peche.app.application.port.in;

import com.peche.app.application.dto.request.CreateCustomerRequest;
import com.peche.app.application.dto.response.CustomerResponse;

/**
 * Puerto de entrada (Use Case) para crear un cliente
 * Single Responsibility Principle: Un caso de uso, una responsabilidad
 */
public interface CreateCustomerUseCase {

    /**
     * Crea un nuevo cliente
     *
     * @param request datos del cliente a crear
     * @return cliente creado
     * @throws com.peche.app.application.exceptions.EmailAlreadyExistsException si el email ya existe
     */
    CustomerResponse execute(CreateCustomerRequest request);
}

