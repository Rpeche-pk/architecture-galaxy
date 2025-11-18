package com.lrpa.app.domain.usecase;

import com.lrpa.app.controller.dto.requestdto.ClienteDto;
import com.lrpa.app.controller.dto.requestdto.ClienteUpdateDto;
import com.lrpa.app.controller.dto.responsedto.ClienteResponseDto;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;

public interface ClienteService {

    List<ClienteDto> getAll();

    Optional<ClienteDto> getClienteByCelular(String celular);

    Optional<ClienteDto> getClienteByEmail(String email);

    ResponseEntity<ClienteResponseDto> save(ClienteDto newCustomer);

    Optional<ClienteDto> update(Long idCliente, ClienteUpdateDto modifyCustomer);

    List<ClienteDto> getPedidosGreaterThanEqual(int cantidadPedidos);

    boolean updateClienteStatus(String celular, boolean estado);

    boolean delete(String celular);
}
