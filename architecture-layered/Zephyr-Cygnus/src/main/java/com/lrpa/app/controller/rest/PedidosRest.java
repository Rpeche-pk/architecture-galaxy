package com.lrpa.app.controller.rest;

import com.lrpa.app.controller.dto.requestdto.ClienteDto;
import com.lrpa.app.controller.dto.requestdto.PedidosRequestDto;
import com.lrpa.app.controller.dto.responsedto.ClienteResponseDto;
import com.lrpa.app.domain.usecase.PedidoService;
import com.lrpa.app.persistance.entity.Pedido;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/api/pedidos")
public class PedidosRest {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping
    public ResponseEntity<List<Pedido>> getAllPedidos() {
        List<Pedido> pedido = pedidoService.getAll();
        return ResponseEntity.ok().body(pedido);
    }
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody PedidosRequestDto pedidosRequestDto) {
        Pedido save = pedidoService.save(pedidosRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }
}
