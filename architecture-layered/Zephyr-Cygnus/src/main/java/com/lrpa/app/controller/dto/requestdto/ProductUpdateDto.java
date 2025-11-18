package com.lrpa.app.controller.dto.requestdto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestDto
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductUpdateDto implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    private ProductoDto productoDto;
    private List<String> imagenes;
    /*@Builder(builderMethodName = "productUpdateBuilder")
    public ProductUpdateDto(Long id, @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco") @NotEmpty(message = "Este campo no puede estar vacío.") String nombre, String descripcion, @Digits(integer = 6, fraction = 2) @Min(0) BigDecimal precio, @NotBlank(message = "Este campo no debe consistir solo en espacios en blanco") @NotEmpty(message = "Este campo no puede estar vacío.") @Pattern(regexp = "^[a-zA-Z ]+$", message = "No se permite carácteres especiales y números.") String estado, List<ImageRequestDto> imagenes) {
        super(id, nombre, descripcion, precio, estado);
        this.imagenes = imagenes;
    }*/
}
