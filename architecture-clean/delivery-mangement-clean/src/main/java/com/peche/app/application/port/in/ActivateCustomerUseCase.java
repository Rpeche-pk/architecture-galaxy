package com.peche.app.application.port.in;

/**
 * Puerto de entrada (Use Case) para activar un cliente
 */
public interface ActivateCustomerUseCase {

    /**
     * Activa un cliente
     *
     * @param id ID del cliente
     * @throws com.peche.app.application.exceptions.CustomerNotFoundException si el cliente no existe
     */
    void activate(Long id);
}

