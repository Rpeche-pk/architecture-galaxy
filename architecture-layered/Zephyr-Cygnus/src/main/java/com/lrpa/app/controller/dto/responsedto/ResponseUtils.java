package com.lrpa.app.controller.dto.responsedto;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

public class ResponseUtils {

    private ResponseUtils(){

    }
    public static ResponseEntity<?> getResponseEntity(Map<?,?> responseMessage, HttpStatus httpStatus){
        return new ResponseEntity<>(responseMessage, httpStatus);
    }

}
