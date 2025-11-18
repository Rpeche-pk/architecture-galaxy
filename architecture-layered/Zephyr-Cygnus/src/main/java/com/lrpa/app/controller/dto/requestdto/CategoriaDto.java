package com.lrpa.app.controller.dto.requestdto;

import com.lrpa.app.persistance.entity.Producto;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestdto
 * @license Lrpa, zephyr cygnus
 * @since 24/9/2023
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaDto {

    @NotBlank(message = "no debe consistir solo en espacios en blanco")
    @NotEmpty(message = "no puede estar vacío. Ingrese el nombre de la categoria")
    private String nombre;

    private String descripcion;

}
