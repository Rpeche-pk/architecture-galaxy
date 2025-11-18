package com.lrpa.app.exception;

import jakarta.persistence.EntityNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    /**
     * Sirve para mostrar los mensajes de spring validator
     *
     * @param exception
     * @param headers
     * @param status
     * @param webRequest
     * @return
     */
    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException exception, HttpHeaders headers, HttpStatusCode status, WebRequest webRequest) {
        List<String> errors = exception.getBindingResult().getFieldErrors()
                .stream()
                .map(e -> "El campo " + e.getField() + " " + e.getDefaultMessage())
                .sorted()
                .toList();

        HttpResponseMessage error = HttpResponseMessage.builder()
                .date(LocalDateTime.now())
                .path(webRequest.getDescription(false).replace("uri=", ""))
                .message(errors.toString())
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * USANDO PROBLEM DETAILS PARA MANEJAR EXCEPCIONES YA NO USARIAMOS UNA CLASE PARA MAPEARLO
     *
     * @param ex
     * @param webRequest
     * @return
     */
    @ExceptionHandler(value = InvalidEmailException.class)
    public ProblemDetail handleNotFoundException(RuntimeException ex, WebRequest webRequest) {
        return ProblemDetail
                .forStatusAndDetail
                        (HttpStatus.UNPROCESSABLE_ENTITY, ex.getLocalizedMessage());
    }

    /**
     * el servidor no pudo entender la solicitud del cliente debido a que está mal formada, incompleta o tiene algún tipo de error sintáctico
     *
     * @param exception
     * @param webRequest
     * @return
     */
    @ExceptionHandler(value = {BadRequestException.class})
    public ResponseEntity<HttpResponseMessage> handleBadRequestException(BadRequestException exception,
                                                                         WebRequest webRequest) {
        HttpResponseMessage error = HttpResponseMessage.builder()
                .message(exception.getMessage())
                .date(LocalDateTime.now())
                .path(webRequest.getDescription(false).replace("uri=", ""))
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    /**
     * El servidor no puede encontrar la URL o el recurso al que se hace referencia en la solicitud.
     *
     * @param exception
     * @param webRequest
     * @return
     */
    @ExceptionHandler(value = {ResourceNotFoundException.class, EntityNotFoundException.class})
    public ResponseEntity<HttpResponseMessage> handleNotFoundResource(RuntimeException exception,
                                                                      WebRequest webRequest) {

        HttpResponseMessage error = HttpResponseMessage.builder()
                .message(exception.getMessage())
                .date(LocalDateTime.now())
                .path(webRequest.getDescription(false).replace("uri=", ""))
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(value = {GenericException.class})
    public ProblemDetail genericExceptionHandler(GenericException genericException, HttpServletRequest request) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                genericException.getHttpStatus(), genericException.getLocalizedMessage()
        );
        problemDetail.setType(URI.create(request.getRequestURL().toString())); //getDescription(false).replace("uri=","")
        problemDetail.setTitle(genericException.getHttpStatus().getReasonPhrase());
        problemDetail.setProperty("date", LocalDateTime.now());
        return problemDetail;
    }

    /**
     * Si la Entidad tiene como propiedad unique lanza este error
     *
     * @param ex
     * @param request
     * @return
     */
    @ExceptionHandler(value = {DuplicateEntityException.class})
    public ProblemDetail handleDuplicateEntityException(DuplicateEntityException ex, HttpServletRequest request) {
        ProblemDetail problemDetails = ProblemDetail
                .forStatusAndDetail
                        (HttpStatus.BAD_REQUEST, ex.getMostSpecificCause().getMessage());
        problemDetails.setProperty("date", LocalDateTime.now());
        problemDetails.setType(URI.create(request.getRequestURL().toString()));
        return problemDetails;
    }

    /**
     * Para controlar los valores que vienen nulos de la petición o los que lanzen nullPointerException
     *
     * @param ex
     * @return
     */
    @ExceptionHandler(NullPointerException.class)
    public ResponseEntity<HttpResponseMessage> handleNullPointerException(NullPointerException ex, WebRequest webRequest) {
        HttpResponseMessage error = HttpResponseMessage.builder()
                .message(ex.getMessage())
                .date(LocalDateTime.now())
                .path(webRequest.getDescription(false).replace("uri=", ""))
                .status(HttpStatus.NOT_FOUND.value())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    //    === ApiConstraintViolationException ===
    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<HttpResponseMessage> handleConstraintViolationException(ConstraintViolationException constraintViolationException, WebRequest webRequest) {
        List<String> details = new ArrayList<>();
        for (ConstraintViolation<?> violation : constraintViolationException.getConstraintViolations()) {
            details.add(violation.getPropertyPath() + ": " + violation.getMessage());
        }
        var apiConstraintViolationException = HttpResponseMessage.builder()
                .message(details.toString())
                .date(LocalDateTime.now())
                .path(webRequest.getDescription(false).replace("uri=", ""))
                .status(HttpStatus.BAD_REQUEST.value())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiConstraintViolationException);
    }


}
