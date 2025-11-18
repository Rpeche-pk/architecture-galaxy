package com.lrpa.app.persistance.enums;

import lombok.Getter;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.enums
 * @license Lrpa, zephyr cygnus
 * @since 13/9/2023
 */
@Getter
public enum EstadoProducto {
    AVAILABLE("AVAILABLE"), // Disponible
    SOLD_OUT("SOLD OUT"),   // Agotado
    TEMPORARILY_UNAVAILABLE("TEMPORARILY UNAVAILABLE"), // Temporalmente no disponible
    DISCONTINUED("DISCONTINUED"); // Descatalogado
    private final String stateDescription;
    EstadoProducto(String stateDescription) {
        this.stateDescription = stateDescription;
    }

}