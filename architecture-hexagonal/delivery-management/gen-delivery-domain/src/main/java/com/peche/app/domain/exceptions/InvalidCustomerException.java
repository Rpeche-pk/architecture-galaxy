package com.peche.app.domain.exceptions;

public class InvalidCustomerException extends DomainException {

    public InvalidCustomerException(String message) {
        super(message);
    }

    public InvalidCustomerException(String message, Throwable cause) {
        super(message, cause);
    }
}

