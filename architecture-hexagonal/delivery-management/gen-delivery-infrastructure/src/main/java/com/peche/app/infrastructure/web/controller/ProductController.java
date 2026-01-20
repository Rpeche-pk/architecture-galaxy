package com.peche.app.infrastructure.web.controller;

import com.peche.app.application.port.input.ProductUseCase;
import com.peche.app.domain.entities.Product;
import com.peche.app.infrastructure.web.dto.ApiResponse;
import com.peche.app.infrastructure.web.dto.ProductResponse;
import com.peche.app.infrastructure.web.exception.ResourceNotFoundException;
import com.peche.app.infrastructure.web.mapper.ProductMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductUseCase productUseCase;
    private final ProductMapper productMapper;

    public ProductController(
            ProductUseCase productUseCase,
            ProductMapper productMapper) {
        this.productUseCase = productUseCase;
        this.productMapper = productMapper;
    }

    @GetMapping("/available")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAvailableProducts() {
        log.info("Consultando productos disponibles");

        List<Product> products = productUseCase.getAvailableProducts();
        List<ProductResponse> responses = productMapper.toResponseList(products);

        return ResponseEntity.ok(
                ApiResponse.success("Productos disponibles obtenidos exitosamente", responses));
    }


    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable Long id) {
        log.info("Consultando producto con ID: {}", id);

        Product product = productUseCase.findProductById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado"));

        ProductResponse response = productMapper.toResponse(product);
        return ResponseEntity.ok(ApiResponse.success(response));
    }


    @GetMapping("/category/{category}")
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getProductsByCategory(
            @PathVariable String category) {

        log.info("Consultando productos de la categoría: {}", category);

        List<Product> products = productUseCase.getProductsByCategory(category);
        List<ProductResponse> responses = productMapper.toResponseList(products);

        return ResponseEntity.ok(
                ApiResponse.success("Productos de la categoría obtenidos exitosamente", responses));
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<ProductResponse>>> getAllProducts() {
        log.info("Consultando todos los productos");

        List<Product> products = productUseCase.getAllProducts();
        List<ProductResponse> responses = productMapper.toResponseList(products);

        return ResponseEntity.ok(
                ApiResponse.success("Todos los productos obtenidos exitosamente", responses));
    }
}
