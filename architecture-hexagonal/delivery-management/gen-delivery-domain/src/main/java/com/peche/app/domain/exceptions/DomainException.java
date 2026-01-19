package com.peche.app.domain.exceptions;

/**
 * Excepción base para todas las excepciones del dominio de delivery
 */
public class DomainException extends RuntimeException {

    public DomainException(String message) {
        super(message);
    }

    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}

