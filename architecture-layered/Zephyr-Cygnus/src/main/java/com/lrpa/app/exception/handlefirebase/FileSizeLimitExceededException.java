package com.lrpa.app.exception.handlefirebase;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * @author ROMULO
 * @package com.lrpa.app.exception.handlefirebase
 * @license Lrpa, zephyr cygnus
 * @since 12/9/2023
 */
public class FileSizeLimitExceededException extends RuntimeException{
    public FileSizeLimitExceededException(String message) {
        super(message);
    }
}
