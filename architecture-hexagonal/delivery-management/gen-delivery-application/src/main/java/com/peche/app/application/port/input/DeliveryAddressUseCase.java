package com.peche.app.application.port.input;

import com.peche.app.domain.entities.DeliveryAddress;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para casos de uso relacionados con DeliveryAddress
 * Define las operaciones que puede realizar el sistema sobre direcciones de entrega
 */
public interface DeliveryAddressUseCase {

    /**
     * Crea una nueva dirección de entrega
     * @param address Dirección a crear
     * @return Dirección creada con ID generado
     */
    DeliveryAddress createAddress(DeliveryAddress address);

    /**
     * Actualiza una dirección existente
     * @param id ID de la dirección a actualizar
     * @param address Datos actualizados de la dirección
     * @return Dirección actualizada
     */
    DeliveryAddress updateAddress(Long id, DeliveryAddress address);

    /**
     * Busca una dirección por su ID
     * @param id ID de la dirección
     * @return Optional con la dirección si existe
     */
    Optional<DeliveryAddress> findAddressById(Long id);

    /**
     * Obtiene todas las direcciones
     * @return Lista de todas las direcciones
     */
    List<DeliveryAddress> getAllAddresses();

    /**
     * Obtiene direcciones por ciudad
     * @param city Ciudad
     * @return Lista de direcciones en la ciudad
     */
    List<DeliveryAddress> getAddressesByCity(String city);

    /**
     * Obtiene direcciones por estado/provincia
     * @param state Estado o provincia
     * @return Lista de direcciones en el estado
     */
    List<DeliveryAddress> getAddressesByState(String state);

    /**
     * Obtiene direcciones por código postal
     * @param zipCode Código postal
     * @return Lista de direcciones con el código postal
     */
    List<DeliveryAddress> getAddressesByZipCode(String zipCode);

    /**
     * Valida una dirección de entrega
     * @param address Dirección a validar
     * @return true si es válida, false en caso contrario
     */
    boolean validateAddress(DeliveryAddress address);

    /**
     * Elimina una dirección
     * @param id ID de la dirección a eliminar
     */
    void deleteAddress(Long id);
}

