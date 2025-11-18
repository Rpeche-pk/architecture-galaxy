package com.lrpa.app.controller.dto.requestdto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
public class RepartidorRequestDto implements Serializable {

    @Pattern(regexp = "^[a-zA-ZÑñ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío. Ingrese su nombre")
    private String nombre;

    @Pattern(regexp = "^[a-zA-ZñÑ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "no puede estar vacío. Ingrese sus apellidos")
    private String apellido;

    @NotEmpty(message = "Debe ingresar un número de dni")
    private String dni;


}
