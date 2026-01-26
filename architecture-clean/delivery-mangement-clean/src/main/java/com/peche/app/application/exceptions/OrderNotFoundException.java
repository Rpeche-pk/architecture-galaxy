package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando una orden no es encontrada
 */
public class OrderNotFoundException extends ApplicationException {

    public OrderNotFoundException(Long id) {
        super(String.format("Orden con ID %d no fue encontrada", id));
    }
}

