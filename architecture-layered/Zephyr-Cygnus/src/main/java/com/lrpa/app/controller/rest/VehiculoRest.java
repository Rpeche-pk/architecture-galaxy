package com.lrpa.app.controller.rest;

import com.lrpa.app.controller.dto.requestdto.PedidosRequestDto;
import com.lrpa.app.controller.dto.requestdto.VehiculoRequestDto;
import com.lrpa.app.domain.usecase.VehiculoService;
import com.lrpa.app.persistance.entity.Pedido;
import com.lrpa.app.persistance.entity.Vehiculo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("v1/api/vehiculos")
public class VehiculoRest {

    @Autowired
    private VehiculoService vehiculoService;

    @GetMapping
    public ResponseEntity<List<Vehiculo>> getAllPedidos() {
        List<Vehiculo> vehiculo = vehiculoService.getAll();
        return ResponseEntity.ok().body(vehiculo);
    }
    @PostMapping
    public ResponseEntity<?> save(@Valid @RequestBody VehiculoRequestDto vehiculoRequestDto) {
        Vehiculo save = vehiculoService.save(vehiculoRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(save);
    }

}
