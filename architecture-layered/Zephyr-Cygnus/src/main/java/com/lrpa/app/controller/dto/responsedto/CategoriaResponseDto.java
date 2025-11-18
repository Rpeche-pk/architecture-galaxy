package com.lrpa.app.controller.dto.responsedto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.responsedto
 * @license Lrpa, zephyr cygnus
 * @since 24/9/2023
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CategoriaResponseDto {
    private Long id;
    private String nombre;
    private String descripcion;

}
