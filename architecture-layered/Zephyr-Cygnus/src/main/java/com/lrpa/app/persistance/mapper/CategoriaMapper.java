package com.lrpa.app.persistance.mapper;

import com.lrpa.app.controller.dto.requestdto.CategoriaDto;
import com.lrpa.app.controller.dto.responsedto.CategoriaResponseDto;
import com.lrpa.app.persistance.entity.CategoriaProducto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.mapper
 * @license Lrpa, zephyr cygnus
 * @since 24/9/2023
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoriaMapper {


    @Mapping(target = "updateCategoria", ignore = true)
    @Mapping(target = "id", ignore = true)
    CategoriaProducto toCategoriaEnity(CategoriaDto categoriaDto);
    //@Mapping(target = "nombre",ignore = true)
    CategoriaResponseDto toCategoriaResponseDto(CategoriaProducto categoriaProducto);
}
