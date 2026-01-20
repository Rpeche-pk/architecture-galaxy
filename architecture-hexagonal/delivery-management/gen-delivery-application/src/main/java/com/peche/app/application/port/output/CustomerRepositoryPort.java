package com.peche.app.application.port.output;

import com.peche.app.domain.entities.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepositoryPort {

    /**
     * Guarda o actualiza un cliente
     * @param customer Cliente a guardar
     * @return Cliente guardado con el ID generado
     */
    Customer save(Customer customer);

    /**
     * Busca un cliente por su ID
     * @param id ID del cliente
     * @return Optional con el cliente si existe
     */
    Optional<Customer> findById(Long id);

    /**
     * Busca un cliente por su email
     * @param email Email del cliente
     * @return Optional con el cliente si existe
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Busca todos los clientes
     * @return Lista de todos los clientes
     */
    List<Customer> findAll();

    /**
     * Busca clientes activos
     * @return Lista de clientes activos
     */
    List<Customer> findAllActive();

    /**
     * Elimina un cliente por su ID
     * @param id ID del cliente a eliminar
     */
    void deleteById(Long id);

    /**
     * Verifica si existe un cliente con el email especificado
     * @param email Email a verificar
     * @return true si existe, false en caso contrario
     */
    boolean existsByEmail(String email);
}

