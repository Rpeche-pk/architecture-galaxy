package com.lrpa.app.controller.dto.requestdto;

import jakarta.validation.constraints.Pattern;
import lombok.Builder;
import lombok.Getter;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestDto
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Getter
@Builder
public class ClienteUpdateDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    @Pattern(regexp = "^[a-zA-ZÑñ ]+$", message = "No se permite carácteres especiales y números.")
    private String nombre;

    @Pattern(regexp = "^[a-zA-ZñÑ ]+$", message = "No se permite carácteres especiales y números.")
    private String apellido;

    @Pattern(regexp = "^[a-z0-9ñÑ]+(?!.*(?:\\+{2,}|\\-{2,}|\\.{2,}))(?:[\\.+\\-_]{0,1}[a-z0-9Ññ])*@gmail\\.com$", message = "Debe ser un correo tipo gmail.")
    private String email;

    @Pattern(regexp = "^[0-9]{9}$", message = "El número de celular debe tener 9 dígitos")
    private String celular;

    private String direccion;

    private String referencia;

    private String distrito;
}
