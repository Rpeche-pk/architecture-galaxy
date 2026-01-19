package com.peche.app.domain.exceptions;

public class InvalidProductException extends DomainException {

    public InvalidProductException(String message) {
        super(message);
    }

    public InvalidProductException(String message, Throwable cause) {
        super(message, cause);
    }
}

