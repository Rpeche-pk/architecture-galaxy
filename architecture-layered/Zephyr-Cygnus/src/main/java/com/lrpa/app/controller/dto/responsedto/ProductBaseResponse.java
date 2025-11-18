package com.lrpa.app.controller.dto.responsedto;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.responsedto
 * @license Lrpa, zephyr cygnus
 * @since 13/9/2023
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductBaseResponse implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    private String descripcion;
    private BigDecimal precio;
}
