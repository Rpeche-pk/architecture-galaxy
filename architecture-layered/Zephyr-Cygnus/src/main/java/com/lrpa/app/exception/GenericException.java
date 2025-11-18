package com.lrpa.app.exception;

import lombok.*;
import org.springframework.http.HttpStatus;

import java.io.Serial;

@Setter
@Getter
//@AllArgsConstructor
@RequiredArgsConstructor
public class GenericException extends RuntimeException{
    @Serial
    private static final long serialVersionUID = 1L;
    private final String message;
    private final HttpStatus httpStatus;

}
