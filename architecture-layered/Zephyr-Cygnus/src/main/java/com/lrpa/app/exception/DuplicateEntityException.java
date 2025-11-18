package com.lrpa.app.exception;

import org.springframework.dao.DataIntegrityViolationException;

import java.io.Serial;

public class DuplicateEntityException extends DataIntegrityViolationException {
    @Serial
    private static final long serialVersionUID = 1L;
    public DuplicateEntityException(String msg) {
        super(msg);
    }

    public DuplicateEntityException(String msg, Throwable cause) {
        super(msg, cause);
    }
}
