package com.peche.app.application.port.output;

import com.peche.app.domain.entities.DeliveryAddress;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para operaciones de persistencia de DeliveryAddress
 * Define el contrato que debe cumplir cualquier adaptador de persistencia
 */
public interface DeliveryAddressRepositoryPort {

    /**
     * Guarda o actualiza una dirección de entrega
     * @param address Dirección a guardar
     * @return Dirección guardada con el ID generado
     */
    DeliveryAddress save(DeliveryAddress address);

    /**
     * Busca una dirección por su ID
     * @param id ID de la dirección
     * @return Optional con la dirección si existe
     */
    Optional<DeliveryAddress> findById(Long id);

    /**
     * Busca todas las direcciones
     * @return Lista de todas las direcciones
     */
    List<DeliveryAddress> findAll();

    /**
     * Busca direcciones por ciudad
     * @param city Ciudad
     * @return Lista de direcciones en la ciudad
     */
    List<DeliveryAddress> findByCity(String city);

    /**
     * Busca direcciones por estado/provincia
     * @param state Estado o provincia
     * @return Lista de direcciones en el estado
     */
    List<DeliveryAddress> findByState(String state);

    /**
     * Busca direcciones por código postal
     * @param zipCode Código postal
     * @return Lista de direcciones con el código postal
     */
    List<DeliveryAddress> findByZipCode(String zipCode);

    /**
     * Elimina una dirección por su ID
     * @param id ID de la dirección a eliminar
     */
    void deleteById(Long id);

    /**
     * Verifica si existe una dirección con el ID especificado
     * @param id ID de la dirección
     * @return true si existe, false en caso contrario
     */
    boolean existsById(Long id);
}

