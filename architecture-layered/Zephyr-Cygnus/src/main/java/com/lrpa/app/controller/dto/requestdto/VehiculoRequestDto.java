package com.lrpa.app.controller.dto.requestdto;

import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class VehiculoRequestDto implements Serializable {

    @Pattern(regexp = "^[A-Z]{2}-[0-9]{3}-[A-Z]{2}", message = "El número de patente debe ser tipo AA-333-AA")
    private String placa;

    private String marca;

    private String modelo;

    @Pattern(regexp = "^(19|20)\\d{2}$", message = "Ingrese un año válido comprendido entre 1900-2099")
    private String anio;



}
