package com.peche.app.application.port.in;

import com.peche.app.application.dto.response.CustomerResponse;

/**
 * Puerto de entrada (Use Case) para obtener un cliente por ID
 */
public interface GetCustomerByIdUseCase {

    /**
     * Obtiene un cliente por su ID
     *
     * @param id ID del cliente
     * @return cliente encontrado
     * @throws com.peche.app.application.exceptions.CustomerNotFoundException si el cliente no existe
     */
    CustomerResponse execute(Long id);
}

