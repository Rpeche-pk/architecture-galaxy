package com.peche.app.application.port.out;

import com.peche.app.domain.entity.Customer;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para Customer (Interface Segregation Principle)
 * Define el contrato para la persistencia de clientes
 */
public interface CustomerPort {

    /**
     * Guarda o actualiza un cliente
     */
    Customer save(Customer customer);

    /**
     * Busca un cliente por ID
     */
    Optional<Customer> findById(Long id);

    /**
     * Busca un cliente por email
     */
    Optional<Customer> findByEmail(String email);

    /**
     * Verifica si existe un cliente con el email dado
     */
    boolean existsByEmail(String email);

    /**
     * Lista todos los clientes activos
     */
    List<Customer> findAllActive();

    /**
     * Elimina un cliente (soft delete recomendado)
     */
    void delete(Long id);

    /**
     * Busca clientes por nombre (búsqueda parcial)
     */
    List<Customer> findByNameContaining(String name);
}

