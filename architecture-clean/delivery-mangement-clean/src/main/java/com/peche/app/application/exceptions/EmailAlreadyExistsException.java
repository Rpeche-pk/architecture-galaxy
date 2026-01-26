package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando un email ya está en uso
 */
public class EmailAlreadyExistsException extends ApplicationException {

    public EmailAlreadyExistsException(String email) {
        super(String.format("El email '%s' ya está registrado", email));
    }
}

