package com.lrpa.app.controller.dto.responsedto;

import lombok.*;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Setter
public class ClienteResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String apellido;
    private String celular;
    private String direccion;
}
