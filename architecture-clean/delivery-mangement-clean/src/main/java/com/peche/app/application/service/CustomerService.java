package com.peche.app.application.service;

import com.peche.app.application.dto.request.CreateCustomerRequest;
import com.peche.app.application.dto.request.UpdateCustomerRequest;
import com.peche.app.application.dto.response.CustomerResponse;
import com.peche.app.application.exceptions.CustomerNotFoundException;
import com.peche.app.application.exceptions.EmailAlreadyExistsException;
import com.peche.app.application.mapper.CustomerMapper;
import com.peche.app.application.port.in.*;
import com.peche.app.application.port.out.CustomerPort;
import com.peche.app.domain.entity.Customer;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio que implementa todos los casos de uso de Customer
 * Aplica principios SOLID:
 * - Single Responsibility: Maneja lógica de aplicación para Customer
 * - Open/Closed: Extensible mediante nuevos use cases
 * - Dependency Inversion: Depende de abstracciones (ports)
 */
@Service
@Transactional
public class CustomerService implements
        CreateCustomerUseCase,
        UpdateCustomerUseCase,
        GetCustomerByIdUseCase,
        GetAllActiveCustomersUseCase,
        ActivateCustomerUseCase,
        DeactivateCustomerUseCase {

    private final CustomerPort customerPort;
    private final CustomerMapper customerMapper;

    public CustomerService(CustomerPort customerPort, CustomerMapper customerMapper) {
        this.customerPort = customerPort;
        this.customerMapper = customerMapper;
    }

    @Override
    public CustomerResponse execute(CreateCustomerRequest request) {
        // Validar que el email no exista
        if (customerPort.existsByEmail(request.email())) {
            throw new EmailAlreadyExistsException(request.email());
        }

        // Crear entidad de dominio
        Customer customer = customerMapper.toEntity(request);

        // Persistir
        Customer savedCustomer = customerPort.save(customer);

        // Retornar DTO de respuesta
        return customerMapper.toResponse(savedCustomer);
    }

    @Override
    public CustomerResponse execute(Long id, UpdateCustomerRequest request) {
        // Buscar cliente
        Customer customer = customerPort.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));

        // Actualizar datos (el dominio valida)
        customerMapper.updateEntity(customer, request);

        // Persistir
        Customer updatedCustomer = customerPort.save(customer);

        // Retornar DTO de respuesta
        return customerMapper.toResponse(updatedCustomer);
    }

    @Override
    @Transactional(readOnly = true)
    public CustomerResponse execute(Long id) {
        Customer customer = customerPort.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));

        return customerMapper.toResponse(customer);
    }

    @Override
    @Transactional(readOnly = true)
    public List<CustomerResponse> execute() {
        List<Customer> customers = customerPort.findAllActive();
        return customerMapper.toResponseList(customers);
    }

    @Override
    public void activate(Long id) {
        Customer customer = customerPort.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));

        customer.activate();
        customerPort.save(customer);
    }

    @Override
    public void deactivate(Long id) {
        Customer customer = customerPort.findById(id)
            .orElseThrow(() -> new CustomerNotFoundException(id));

        customer.deactivate();
        customerPort.save(customer);
    }
}

