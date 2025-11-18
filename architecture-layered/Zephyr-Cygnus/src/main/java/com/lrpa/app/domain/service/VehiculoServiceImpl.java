package com.lrpa.app.domain.service;

import com.lrpa.app.controller.dto.requestdto.VehiculoRequestDto;
import com.lrpa.app.domain.usecase.VehiculoService;
import com.lrpa.app.persistance.entity.Vehiculo;
import com.lrpa.app.persistance.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VehiculoServiceImpl implements VehiculoService {

    @Autowired
    private VehiculoRepository vehiculoRepository;

    @Override
    public List<Vehiculo> getAll() {

        List<Vehiculo> listaVehiculos = vehiculoRepository.findAll();

        return listaVehiculos;
    }

    @Override
    public Vehiculo save(VehiculoRequestDto vehiculoRequestDto) {

        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setPlaca(vehiculoRequestDto.getPlaca());
        vehiculo.setModelo(vehiculoRequestDto.getModelo());
        vehiculo.setMarca(vehiculoRequestDto.getMarca());
        vehiculo.setAnio(vehiculoRequestDto.getAnio());

        vehiculoRepository.save(vehiculo);

        return vehiculo;
    }
}

