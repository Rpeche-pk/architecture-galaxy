package com.peche.app.application.service;

import com.peche.app.application.dto.request.CreateProductRequest;
import com.peche.app.application.dto.response.ProductResponse;
import com.peche.app.application.exceptions.ProductNotFoundException;
import com.peche.app.application.mapper.ProductMapper;
import com.peche.app.application.port.in.*;
import com.peche.app.application.port.out.ProductPort;
import com.peche.app.domain.entity.Product;
import com.peche.app.domain.valueobject.Money;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

/**
 * Servicio que implementa todos los casos de uso de Product
 */
@Service
@Transactional
public class ProductService implements
        CreateProductUseCase,
        GetAvailableProductsUseCase,
        GetProductsByCategoryUseCase,
        AddProductStockUseCase,
        UpdateProductPriceUseCase {

    private final ProductPort productPort;
    private final ProductMapper productMapper;

    public ProductService(ProductPort productPort, ProductMapper productMapper) {
        this.productPort = productPort;
        this.productMapper = productMapper;
    }

    @Override
    public ProductResponse execute(CreateProductRequest request) {
        // Crear entidad de dominio
        Product product = productMapper.toEntity(request);

        // Persistir
        Product savedProduct = productPort.save(product);

        // Retornar DTO de respuesta
        return productMapper.toResponse(savedProduct);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> execute() {
        List<Product> products = productPort.findAllAvailable();
        return productMapper.toResponseList(products);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> execute(String category) {
        List<Product> products = productPort.findAvailableByCategory(category);
        return productMapper.toResponseList(products);
    }

    @Override
    public void execute(Long productId, Integer quantity) {
        Product product = productPort.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(productId));

        product.addStock(quantity);
        productPort.save(product);
    }

    @Override
    public void execute(Long productId, BigDecimal newPrice) {
        Product product = productPort.findById(productId)
            .orElseThrow(() -> new ProductNotFoundException(productId));

        product.updatePrice(Money.of(newPrice));
        productPort.save(product);
    }
}

