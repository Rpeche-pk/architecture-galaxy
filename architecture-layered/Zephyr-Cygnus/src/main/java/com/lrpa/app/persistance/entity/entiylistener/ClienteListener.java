package com.lrpa.app.persistance.entity.entiylistener;

import com.lrpa.app.persistance.entity.Cliente;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.entity.entiylistener
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Component
public class ClienteListener {

    @PrePersist
    public void onCreate(Cliente cliente) {
        cliente.setFecha_registro(LocalDateTime.now());
        cliente.setEstado(Boolean.TRUE);
    }

    @PreUpdate
    public void beforeUpdate(Cliente cliente) {
        cliente.setFecha_update(LocalDateTime.now());
    }

}
