package com.lrpa.app.domain.service;

import com.lrpa.app.controller.dto.requestdto.PedidosRequestDto;
import com.lrpa.app.domain.usecase.PedidoService;
import com.lrpa.app.persistance.entity.Pedido;
import com.lrpa.app.persistance.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PedidoServiceImpl implements PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;
    @Override
    public Pedido save(PedidosRequestDto pedidosRequestDto) {

        Pedido pedido = new Pedido();
        pedido.setDireccionEntrega(pedidosRequestDto.getDireccionEntrega());
        pedido.setPrecioTotal(pedidosRequestDto.getPrecioTotal());

        return pedidoRepository.save(pedido);
    }

    @Override
    public List<Pedido> getAll() {

        List<Pedido> pedidoList = pedidoRepository.findAll();
        return pedidoList;

    }
}
