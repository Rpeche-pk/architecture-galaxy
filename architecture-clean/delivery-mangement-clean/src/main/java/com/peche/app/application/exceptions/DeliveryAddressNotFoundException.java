package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando una dirección no es encontrada
 */
public class DeliveryAddressNotFoundException extends ApplicationException {

    public DeliveryAddressNotFoundException(Long id) {
        super(String.format("Dirección de entrega con ID %d no fue encontrada", id));
    }
}

