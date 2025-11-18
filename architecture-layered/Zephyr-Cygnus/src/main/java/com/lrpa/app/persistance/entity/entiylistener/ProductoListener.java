package com.lrpa.app.persistance.entity.entiylistener;

import com.lrpa.app.persistance.entity.Producto;
import jakarta.persistence.PrePersist;
import org.springframework.stereotype.Component;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.entity.entiylistener
 * @license Lrpa, zephyr cygnus
 * @since 15/9/2023
 */
@Component
public class ProductoListener {

    @PrePersist
    public void onCreate(Producto producto) {
        producto.setStatus(Boolean.TRUE);
    }
}
