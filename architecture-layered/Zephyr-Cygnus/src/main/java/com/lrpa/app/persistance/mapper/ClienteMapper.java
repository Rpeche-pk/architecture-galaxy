package com.lrpa.app.persistance.mapper;

import com.lrpa.app.controller.dto.requestdto.ClienteDto;
import com.lrpa.app.controller.dto.responsedto.ClienteResponseDto;
import com.lrpa.app.persistance.entity.Cliente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ClienteMapper {

    @Mapping(target = "updateCliente", ignore = true)
    @Mapping(target = "token", ignore = true)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "fecha_update", ignore = true)
    @Mapping(target = "fecha_registro", ignore = true)
    @Mapping(target = "expiracion_token", ignore = true)
    @Mapping(target = "pedidos", ignore = true)
    @Mapping(target = "chatBot", ignore = true)
    Cliente toClienteEntity(ClienteDto clienteDto);

    ClienteDto toClienteDto(Cliente cliente);
    ClienteResponseDto toClienteResponseDto(Cliente cliente);
}