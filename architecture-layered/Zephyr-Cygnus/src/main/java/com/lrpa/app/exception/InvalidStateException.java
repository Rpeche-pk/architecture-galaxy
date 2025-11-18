package com.lrpa.app.exception;

import java.io.Serial;

public class InvalidStateException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;
    private final String value;

    public InvalidStateException(String message, String value) {
        super(message);
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
