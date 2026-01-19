package com.peche.app.domain.exceptions;

public class InvalidDeliveryAddressException extends DomainException {

    public InvalidDeliveryAddressException(String message) {
        super(message);
    }

    public InvalidDeliveryAddressException(String message, Throwable cause) {
        super(message, cause);
    }
}

