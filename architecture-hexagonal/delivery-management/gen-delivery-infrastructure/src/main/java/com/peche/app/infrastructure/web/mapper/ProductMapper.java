package com.peche.app.infrastructure.web.mapper;

import com.peche.app.domain.entities.Product;
import com.peche.app.infrastructure.web.dto.ProductResponse;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductResponse toResponse(Product product);
    List<ProductResponse> toResponseList(List<Product> products);
}
