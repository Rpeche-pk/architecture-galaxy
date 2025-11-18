package com.lrpa.app.controller.dto.responsedto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class GenericResponseDto<T> implements Serializable{
    @Serial
    private static final long serialVersionUID = 1L;
    private boolean success;
    private String message;
    private T data;
}