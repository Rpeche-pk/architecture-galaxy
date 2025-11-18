package com.lrpa.app.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HttpResponseMessage implements Serializable {
    //protected Map<?,?> data;
    @Serial
    private static final long serialVersionUID = 1L;
    private String message;
    private String path;
    private LocalDateTime date;
    private Integer status;
}