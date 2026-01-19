package com.peche.app.application.port.output;

import com.peche.app.domain.entities.Customer;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de salida para operaciones de persistencia de Customer
 * Define el contrato que debe cumplir cualquier adaptador de persistencia
 * Permite que la lógica de aplicación sea independiente de la tecnología de persistencia
 */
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

