package com.lrpa.app.domain.usecase;

import com.lrpa.app.controller.dto.requestdto.PedidosRequestDto;
import com.lrpa.app.persistance.entity.Pedido;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface PedidoService {
    Pedido save(PedidosRequestDto pedidosRequestDto);

    List<Pedido> getAll();
}
