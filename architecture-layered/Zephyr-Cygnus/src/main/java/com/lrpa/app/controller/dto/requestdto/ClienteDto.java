package com.lrpa.app.controller.dto.requestdto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ClienteDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Pattern(regexp = "^[a-zA-ZÑñ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío. Ingrese su nombre")
    private String nombre;

    @Pattern(regexp = "^[a-zA-ZñÑ ]+$", message = "No se permite carácteres especiales y números.")
    @NotBlank(message = "no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "no puede estar vacío. Ingrese sus apellidos")
    private String apellido;

    @NotEmpty(message = "es requerido.")
    @NotBlank(message = "no debe consistir solo en espacios en blanco")
    @Pattern(regexp = "^[a-z0-9ñÑ]+(?!.*(?:\\+{2,}|\\-{2,}|\\.{2,}))(?:[\\.+\\-_]{0,1}[a-z0-9Ññ])*@gmail\\.com$", message = "Debe ser un correo tipo gmail.")
    private String email;

    @Pattern(regexp = "^[0-9]{9}$", message = "El número de celular debe tener 9 dígitos")
    @NotEmpty(message = "Debe ingresar un número de celular")
    private String celular;

    @NotEmpty(message = "No puede ser vacío. Ingrese una dirección")
    private String direccion;

    private String referencia;

    @NotEmpty(message = "No puede ser vacío. Ingrese un distrito")
    private String distrito;

    @JsonIgnore
    private Boolean estado;
}
