package com.peche.app.infrastructure.config;

import com.peche.app.application.port.input.CustomerUseCase;
import com.peche.app.application.port.input.DeliveryAddressUseCase;
import com.peche.app.application.port.input.OrderUseCase;
import com.peche.app.application.port.input.ProductUseCase;
import com.peche.app.application.port.output.CustomerRepositoryPort;
import com.peche.app.application.port.output.DeliveryAddressRepositoryPort;
import com.peche.app.application.port.output.OrderRepositoryPort;
import com.peche.app.application.port.output.ProductRepositoryPort;
import com.peche.app.application.service.CustomerService;
import com.peche.app.application.service.DeliveryAddressService;
import com.peche.app.application.service.OrderService;
import com.peche.app.application.service.ProductService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfig {

    /**
     * Bean para el caso de uso de Order
     *
     * @param orderRepositoryPort Puerto de salida para persistencia de órdenes
     * @return Implementación del caso de uso OrderUseCase
     */
    @Bean
    public OrderUseCase orderUseCase(OrderRepositoryPort orderRepositoryPort) {
        return new OrderService(orderRepositoryPort);
    }

    /**
     * Bean para el caso de uso de Product
     *
     * @param productRepositoryPort Puerto de salida para persistencia de productos
     * @return Implementación del caso de uso ProductUseCase
     */
    @Bean
    public ProductUseCase productUseCase(ProductRepositoryPort productRepositoryPort) {
        return new ProductService(productRepositoryPort);
    }

    /**
     * Bean para el caso de uso de Customer
     *
     * @param customerRepositoryPort Puerto de salida para persistencia de clientes
     * @return Implementación del caso de uso CustomerUseCase
     */
    @Bean
    public CustomerUseCase customerUseCase(CustomerRepositoryPort customerRepositoryPort) {
        return new CustomerService(customerRepositoryPort);
    }

    /**
     * Bean para el caso de uso de DeliveryAddress
     *
     * @param deliveryAddressRepositoryPort Puerto de salida para persistencia de direcciones
     * @return Implementación del caso de uso DeliveryAddressUseCase
     */
    @Bean
    public DeliveryAddressUseCase deliveryAddressUseCase(DeliveryAddressRepositoryPort deliveryAddressRepositoryPort) {
        return new DeliveryAddressService(deliveryAddressRepositoryPort);
    }
}
