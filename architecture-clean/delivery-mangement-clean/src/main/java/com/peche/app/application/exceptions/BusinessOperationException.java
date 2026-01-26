package com.peche.app.application.exceptions;

/**
 * Excepción lanzada cuando una operación de negocio falla
 */
public class BusinessOperationException extends ApplicationException {

    public BusinessOperationException(String message) {
        super(message);
    }

    public BusinessOperationException(String message, Throwable cause) {
        super(message, cause);
    }
}

