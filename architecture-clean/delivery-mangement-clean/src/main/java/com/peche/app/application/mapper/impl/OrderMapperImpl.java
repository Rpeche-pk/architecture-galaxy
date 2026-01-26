package com.peche.app.application.mapper.impl;

import com.peche.app.application.mapper.CustomerMapper;
import com.peche.app.application.mapper.DeliveryAddressMapper;
import com.peche.app.application.mapper.OrderMapper;
import com.peche.app.application.mapper.ProductMapper;
import org.springframework.stereotype.Component;

/**
 * Implementación de OrderMapper con inyección de dependencias
 * Aplica Dependency Inversion Principle
 */
@Component
public class OrderMapperImpl implements OrderMapper {

    private final CustomerMapper customerMapper;
    private final DeliveryAddressMapper deliveryAddressMapper;
    private final ProductMapper productMapper;

    public OrderMapperImpl(CustomerMapper customerMapper,
                          DeliveryAddressMapper deliveryAddressMapper,
                          ProductMapper productMapper) {
        this.customerMapper = customerMapper;
        this.deliveryAddressMapper = deliveryAddressMapper;
        this.productMapper = productMapper;
    }

    @Override
    public CustomerMapper getCustomerMapper() {
        return customerMapper;
    }

    @Override
    public DeliveryAddressMapper getDeliveryAddressMapper() {
        return deliveryAddressMapper;
    }

    @Override
    public ProductMapper getProductMapper() {
        return productMapper;
    }
}

