package com.lrpa.app.persistance.mapper;

import com.lrpa.app.controller.dto.requestdto.ProductoDto;
import com.lrpa.app.controller.dto.responsedto.ProductResponseDto;
import com.lrpa.app.persistance.entity.Producto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.mapper
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,uses = {ImageMapper.class})
public interface ProductoMapper {

    @Mapping(target = "status", ignore = true)
    @Mapping(target = "imagenes", ignore = true)
    @Mapping(target = "promociones", ignore = true)
    @Mapping(target = "detallePedidos", ignore = true)
    @Mapping(source = "categoriaProducto", target = "categoriaProducto.id")
    @Mapping(target = "id", ignore = true)
    Producto toProductEntity(ProductoDto productoDto);


    @Mapping(target = "descripcion",source = "descripcion")
    @Mapping(target = "precio",source = "precio")
    @Mapping(target = "nombre",source = "nombre")
    @Mapping(target = "imagenes",source = "imagenes")
    @Mapping(target = "idCategoria",source = "categoriaProducto.id")
    ProductResponseDto toProductDto(Producto producto);
}
