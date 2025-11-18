package com.lrpa.app.domain.service;

import com.google.common.base.Strings;
import com.lrpa.app.controller.dto.requestdto.ClienteDto;
import com.lrpa.app.controller.dto.requestdto.ClienteUpdateDto;
import com.lrpa.app.controller.dto.responsedto.ClienteResponseDto;
import com.lrpa.app.controller.dto.responsedto.ResponseUtils;
import com.lrpa.app.domain.usecase.ClienteService;
import com.lrpa.app.exception.*;
import com.lrpa.app.persistance.entity.Cliente;
import com.lrpa.app.persistance.mapper.ClienteMapper;
import com.lrpa.app.persistance.repository.ClienteRepository;
import com.lrpa.app.utils.Utility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

@Service
@RequiredArgsConstructor
@Slf4j
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;
    @Override
    @Transactional(readOnly = true)
    public List<ClienteDto> getAll() {
        return clienteRepository.findAll().stream()
                .filter(Cliente::getEstado)
                .map(clienteMapper::toClienteDto)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClienteDto> getClienteByCelular(String celular) {

        Optional<ClienteDto> clienteDto = clienteRepository.findByCelular(celular).map(
                clienteMapper::toClienteDto);
        log.info("getClienteByCelular -> celular {}",celular);
        return Optional.ofNullable(clienteDto.orElseThrow(
                () -> new ResourceNotFoundException("No fue encontrado", "celular", celular)));
        /*
        OPCIÓN 2:
        clienteRepository.findByCelular(celular)
                .map(cliente -> clienteMapper.toClienteDto(cliente))
                .filter(dto -> !dto.getEstado());
         */
        /*
        Opcion 3: SI EL ESTADO ES FALSE POR QUE ESTA INACTIVO
        clienteDto.ifPresent(dto -> {
            if (!dto.getEstado()) {
                throw new InvalidStateException("El cliente esta inactivo con #celular: ",celular);
            }*/
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ClienteDto> getClienteByEmail(String email) {
        Predicate<String> filtro= Utility::validateEmail;

        if(Strings.isNullOrEmpty(email)) throw  new InvalidEmailException("El campo email no debe estar vacío");
        if (!filtro.test(email)) throw new InvalidEmailException("El email debe ser tipo gmail");
        Optional<Cliente> clienteEmail = clienteRepository.findByEmailIgnoreCase(email);

        return Optional.ofNullable(clienteEmail
                .filter(Cliente::getEstado)
                .map(clienteMapper::toClienteDto)
                .orElseThrow(() -> new ResourceNotFoundException("Oops el Cliente no existe o ha sido borrado")));
    }

    @Transactional
    @Modifying
    @Override
    public ResponseEntity<ClienteResponseDto> save(ClienteDto newCustomer) {

        Cliente clienteSave;
        ClienteDto filtro= this.getClienteByCelular(newCustomer.getCelular().trim()).orElse(null);
        ClienteDto filtro2= this.getClienteByEmail(newCustomer.getEmail().trim()).orElse(null);
        if (!Objects.isNull(filtro) || !Objects.isNull(filtro2)) throw new DuplicateEntityException("Oops el cliente ya existe");

        clienteSave = Optional.of(newCustomer)
                .map(clienteMapper::toClienteEntity)
                .map(clienteRepository::save)
                .orElseThrow(() -> new GenericException("Oops ocurrió un error. Celular o email ya existe!!",HttpStatus.BAD_REQUEST));

        ClienteResponseDto clienteResponseDto = clienteMapper.toClienteResponseDto(clienteSave);
        Map<String, Object> response = Map.of("message", "Usuario creado con éxito!!", "cliente", clienteResponseDto);
        return (ResponseEntity<ClienteResponseDto>) ResponseUtils.getResponseEntity(response,HttpStatus.CREATED);
    }

    @Override
    @Transactional
    @Modifying
    public Optional<ClienteDto> update(Long id, ClienteUpdateDto modifyCustomer) {

        Function<ClienteUpdateDto,Optional<Cliente>> clienteId= clienteDto -> clienteRepository.findById(id);
        Optional<Cliente> cliente = clienteId.apply(modifyCustomer);
        if (cliente.isEmpty()) throw new ResourceNotFoundException(String.format("El cliente a modificar con id %d, no se encuentra",id));

        Cliente clienteEntity = cliente.get().updateCliente(modifyCustomer);
        Cliente customer = clienteRepository.save(clienteEntity);
        return Optional.ofNullable(clienteMapper.toClienteDto(customer));
    }

    @Override
    public List<ClienteDto> getPedidosGreaterThanEqual(int cantidadPedidos) {
        return null;
    }

    /**
     * Borrado definitivo de la base de datos
     * @param celular
     * @return
     */
    @Override
    @Transactional
    public boolean delete(String celular) {
        /* de otra manera
        repository.findById(id)
                .ifPresentOrElse(
                        repository::delete,
                        () -> { throw new EntityNotFoundException("No such entity for id " + id);});*/

        if (Strings.isNullOrEmpty(celular))  throw new GenericException("El campo celular no puede ser vacío", HttpStatus.BAD_REQUEST);
        Optional<ClienteDto> clienteByCelular = this.getClienteByCelular(celular);
        if (clienteByCelular.isPresent()) {
            clienteRepository.deleteClienteByCelular(celular);
            return true;
        }
        return false;
    }


    /**
     * Actualizar estado Cliente por numero de celular
     * @param celular
     * @return
     */
    @Override
    @Transactional
    public boolean updateClienteStatus(String celular, boolean estado) {

        if (Strings.isNullOrEmpty(celular))  throw new GenericException("El campo celular no puede ser vacío", HttpStatus.BAD_REQUEST);
        Optional<Cliente> clienteByCell = clienteRepository.findByCelular(celular);

        if (clienteByCell.isEmpty()) {
            throw new ResourceNotFoundException("No fue encontrado","cliente inactivo",celular);
        }
       return this.updateStateCliente(clienteByCell, estado);
    }

    private boolean updateStateCliente(Optional<Cliente> clienteByCelular, boolean state) {
        if (clienteByCelular.isPresent()) {
            Cliente cliente = clienteByCelular.get();
            cliente.setEstado(state);
            return true;
        }
        return false;
    }
}
