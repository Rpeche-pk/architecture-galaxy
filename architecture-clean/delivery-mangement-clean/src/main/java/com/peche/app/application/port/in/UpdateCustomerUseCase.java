package com.peche.app.application.port.in;

import com.peche.app.application.dto.request.UpdateCustomerRequest;
import com.peche.app.application.dto.response.CustomerResponse;

/**
 * Puerto de entrada (Use Case) para actualizar un cliente
 */
public interface UpdateCustomerUseCase {

    /**
     * Actualiza la información de un cliente
     *
     * @param id ID del cliente
     * @param request nuevos datos del cliente
     * @return cliente actualizado
     * @throws com.peche.app.application.exceptions.CustomerNotFoundException si el cliente no existe
     */
    CustomerResponse execute(Long id, UpdateCustomerRequest request);
}

