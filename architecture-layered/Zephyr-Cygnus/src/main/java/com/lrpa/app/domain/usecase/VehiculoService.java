package com.lrpa.app.domain.usecase;

import com.lrpa.app.controller.dto.requestdto.VehiculoRequestDto;
import com.lrpa.app.persistance.entity.Vehiculo;

import java.util.List;

public interface VehiculoService {

    List<Vehiculo> getAll();

    Vehiculo save(VehiculoRequestDto vehiculoRequestDto);
}
