package com.peche.app.application.port.input;

import com.peche.app.domain.entities.Customer;

import java.util.List;
import java.util.Optional;

/**
 * Puerto de entrada para casos de uso relacionados con Customer
 * Define las operaciones que puede realizar el sistema sobre clientes
 */
public interface CustomerUseCase {

    /**
     * Crea un nuevo cliente
     * @param customer Cliente a crear
     * @return Cliente creado con ID generado
     */
    Customer createCustomer(Customer customer);

    /**
     * Actualiza un cliente existente
     * @param id ID del cliente a actualizar
     * @param customer Datos actualizados del cliente
     * @return Cliente actualizado
     */
    Customer updateCustomer(Long id, Customer customer);

    /**
     * Busca un cliente por su ID
     * @param id ID del cliente
     * @return Optional con el cliente si existe
     */
    Optional<Customer> findCustomerById(Long id);

    /**
     * Busca un cliente por su email
     * @param email Email del cliente
     * @return Optional con el cliente si existe
     */
    Optional<Customer> findCustomerByEmail(String email);

    /**
     * Obtiene todos los clientes
     * @return Lista de todos los clientes
     */
    List<Customer> getAllCustomers();

    /**
     * Obtiene todos los clientes activos
     * @return Lista de clientes activos
     */
    List<Customer> getActiveCustomers();

    /**
     * Desactiva un cliente
     * @param id ID del cliente a desactivar
     */
    void deactivateCustomer(Long id);

    /**
     * Activa un cliente
     * @param id ID del cliente a activar
     */
    void activateCustomer(Long id);

    /**
     * Elimina un cliente
     * @param id ID del cliente a eliminar
     */
    void deleteCustomer(Long id);
}

