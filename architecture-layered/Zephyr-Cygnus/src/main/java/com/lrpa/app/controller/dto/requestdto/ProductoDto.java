package com.lrpa.app.controller.dto.requestdto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestDto
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Getter
@Setter
public class ProductoDto {

    private Long id;

    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío.")
    private String nombre;

    private String descripcion;

    @Digits(integer = 6, fraction = 2)
    @Min(value = 0,message = "EL precio debe ser número positivo")
    private BigDecimal precio;

    @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "Este campo no puede estar vacío.")
    @Pattern(regexp = "^[A-Z ]+$", message = "No se permite carácteres especiales y números.")
    private String estado;

    @NotEmpty(message = "Debe ingresar una categoría")
    private Long categoriaProducto;

    private List<String> imageId=new ArrayList<>();
}
