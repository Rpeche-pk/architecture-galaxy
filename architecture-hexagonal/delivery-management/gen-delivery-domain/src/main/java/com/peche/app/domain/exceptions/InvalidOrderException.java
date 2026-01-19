package com.peche.app.domain.exceptions;

public class InvalidOrderException extends DomainException {

    public InvalidOrderException(String message) {
        super(message);
    }

    public InvalidOrderException(String message, Throwable cause) {
        super(message, cause);
    }
}

