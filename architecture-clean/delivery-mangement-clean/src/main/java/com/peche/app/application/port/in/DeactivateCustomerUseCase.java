package com.peche.app.application.port.in;

/**
 * Puerto de entrada (Use Case) para desactivar un cliente
 */
public interface DeactivateCustomerUseCase {

    /**
     * Desactiva un cliente
     *
     * @param id ID del cliente
     * @throws com.peche.app.application.exceptions.CustomerNotFoundException si el cliente no existe
     */
    void deactivate(Long id);
}

