package com.peche.app.application.port.out;

import com.peche.app.domain.entity.DeliveryAddress;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para DeliveryAddress
 */
public interface DeliveryAddressPort {

    /**
     * Guarda o actualiza una dirección
     */
    DeliveryAddress save(DeliveryAddress address);

    /**
     * Busca una dirección por ID
     */
    Optional<DeliveryAddress> findById(Long id);

    /**
     * Lista todas las direcciones de un cliente
     */
    List<DeliveryAddress> findByCustomerId(Long customerId);

    /**
     * Lista todas las direcciones activas de un cliente
     */
    List<DeliveryAddress> findActiveByCustomerId(Long customerId);

    /**
     * Busca la dirección predeterminada de un cliente
     */
    Optional<DeliveryAddress> findDefaultByCustomerId(Long customerId);

    /**
     * Elimina una dirección
     */
    void delete(Long id);
}

