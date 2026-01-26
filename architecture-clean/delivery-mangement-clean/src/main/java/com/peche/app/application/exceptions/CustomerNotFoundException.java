package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando un cliente no es encontrado
 */
public class CustomerNotFoundException extends ApplicationException {

    public CustomerNotFoundException(Long id) {
        super(String.format("Cliente con ID %d no fue encontrado", id));
    }

    public CustomerNotFoundException(String email) {
        super(String.format("Cliente con email '%s' no fue encontrado", email));
    }
}

