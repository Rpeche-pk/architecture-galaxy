package com.peche.app.domain.exceptions;

public class InvalidOrderItemException extends DomainException {

    public InvalidOrderItemException(String message) {
        super(message);
    }

    public InvalidOrderItemException(String message, Throwable cause) {
        super(message, cause);
    }
}

