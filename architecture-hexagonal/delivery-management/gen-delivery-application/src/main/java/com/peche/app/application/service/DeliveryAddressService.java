package com.peche.app.application.service;

import com.peche.app.application.port.input.DeliveryAddressUseCase;
import com.peche.app.application.port.output.DeliveryAddressRepositoryPort;
import com.peche.app.domain.entities.DeliveryAddress;
import com.peche.app.domain.exceptions.InvalidDeliveryAddressException;

import java.util.List;
import java.util.Optional;

public class DeliveryAddressService implements DeliveryAddressUseCase {

    private final DeliveryAddressRepositoryPort addressRepository;

    public DeliveryAddressService(DeliveryAddressRepositoryPort addressRepository) {
        this.addressRepository = addressRepository;
    }

    @Override
    public DeliveryAddress createAddress(DeliveryAddress address) {
        // Validar la dirección
        address.validate();

        // Guardar la dirección
        return addressRepository.save(address);
    }

    @Override
    public DeliveryAddress updateAddress(Long id, DeliveryAddress address) {
        // Verificar que la dirección existe
        DeliveryAddress existingAddress = addressRepository.findById(id)
                .orElseThrow(() -> new InvalidDeliveryAddressException("Dirección no encontrada con ID: " + id));

        // Actualizar campos
        existingAddress.updateAddress(address.getStreet(), address.getNumber(),
                address.getCity(), address.getState(), address.getZipCode(),
                address.getReference());

        // Actualizar coordenadas si están presentes
        if (address.getLatitude() != null && address.getLongitude() != null) {
            existingAddress.updateCoordinates(address.getLatitude(), address.getLongitude());
        }

        // Validar y guardar
        existingAddress.validate();
        return addressRepository.save(existingAddress);
    }

    @Override
    public Optional<DeliveryAddress> findAddressById(Long id) {
        return addressRepository.findById(id);
    }

    @Override
    public List<DeliveryAddress> getAllAddresses() {
        return addressRepository.findAll();
    }

    @Override
    public List<DeliveryAddress> getAddressesByCity(String city) {
        return addressRepository.findByCity(city);
    }

    @Override
    public List<DeliveryAddress> getAddressesByState(String state) {
        return addressRepository.findByState(state);
    }

    @Override
    public List<DeliveryAddress> getAddressesByZipCode(String zipCode) {
        return addressRepository.findByZipCode(zipCode);
    }

    @Override
    public boolean validateAddress(DeliveryAddress address) {
        try {
            address.validate();
            return true;
        } catch (InvalidDeliveryAddressException e) {
            return false;
        }
    }

    @Override
    public void deleteAddress(Long id) {
        if (!addressRepository.existsById(id)) {
            throw new InvalidDeliveryAddressException("Dirección no encontrada con ID: " + id);
        }
        addressRepository.deleteById(id);
    }
}

