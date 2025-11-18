package com.lrpa.app.controller.dto.responsedto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.responseDto
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Getter
public class ProductResponseDto extends ProductBaseResponse{

    @Serial
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final List<ImageResponseDto> imagenes;
    private final Long idCategoria;
    @Builder(builderMethodName = "productBuilder")
    public ProductResponseDto(String descripcion, BigDecimal precio, String nombre, List<ImageResponseDto> imagenes, Long idCategoria) {
        super(descripcion, precio);
        this.nombre = nombre;
        this.imagenes = imagenes;
        this.idCategoria=idCategoria;
    }
}
