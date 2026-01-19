package com.peche.app.application.service;

import com.peche.app.application.port.input.CustomerUseCase;
import com.peche.app.application.port.output.CustomerRepositoryPort;
import com.peche.app.domain.entities.Customer;
import com.peche.app.domain.exceptions.InvalidCustomerException;

import java.util.List;
import java.util.Optional;

public class CustomerService implements CustomerUseCase {

    private final CustomerRepositoryPort customerRepository;

    public CustomerService(CustomerRepositoryPort customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer createCustomer(Customer customer) {
        // Validar que el email no esté duplicado
        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new InvalidCustomerException("Ya existe un cliente con el email: " + customer.getEmail());
        }

        // Validar el cliente (usa las validaciones del dominio)
        customer.validate();

        // Guardar el cliente
        return customerRepository.save(customer);
    }

    @Override
    public Customer updateCustomer(Long id, Customer customer) {
        // Verificar que el cliente existe
        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() -> new InvalidCustomerException("Cliente no encontrado con ID: " + id));

        // Verificar que el email no esté duplicado (si cambió)
        if (!existingCustomer.getEmail().equals(customer.getEmail())
                && customerRepository.existsByEmail(customer.getEmail())) {
            throw new InvalidCustomerException("Ya existe un cliente con el email: " + customer.getEmail());
        }

        // Actualizar campos
        existingCustomer.updatePersonalInfo(customer.getName(), customer.getEmail(), customer.getPhone());

        // Validar y guardar
        existingCustomer.validate();
        return customerRepository.save(existingCustomer);
    }

    @Override
    public Optional<Customer> findCustomerById(Long id) {
        return customerRepository.findById(id);
    }

    @Override
    public Optional<Customer> findCustomerByEmail(String email) {
        return customerRepository.findByEmail(email);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @Override
    public List<Customer> getActiveCustomers() {
        return customerRepository.findAllActive();
    }

    @Override
    public void deactivateCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new InvalidCustomerException("Cliente no encontrado con ID: " + id));

        customer.deactivate();
        customerRepository.save(customer);
    }

    @Override
    public void activateCustomer(Long id) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new InvalidCustomerException("Cliente no encontrado con ID: " + id));

        customer.activate();
        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.findById(id).isPresent()) {
            throw new InvalidCustomerException("Cliente no encontrado con ID: " + id);
        }
        customerRepository.deleteById(id);
    }
}

