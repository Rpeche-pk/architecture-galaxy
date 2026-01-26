package com.peche.app.application.exceptions;

/**
 * Excepción base de la capa de aplicación
 */
public class ApplicationException extends RuntimeException {

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(String message, Throwable cause) {
        super(message, cause);
    }
}

