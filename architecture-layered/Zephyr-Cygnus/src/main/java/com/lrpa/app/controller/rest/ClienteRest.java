package com.lrpa.app.controller.rest;

import com.lrpa.app.controller.dto.requestdto.ClienteDto;
import com.lrpa.app.controller.dto.requestdto.ClienteUpdateDto;
import com.lrpa.app.controller.dto.responsedto.ClienteResponseDto;
import com.lrpa.app.controller.dto.responsedto.GenericResponseDto;
import com.lrpa.app.domain.usecase.ClienteService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponents;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("v1/api/customers")
public class ClienteRest {

    private final ClienteService clienteService;
    @GetMapping
    public ResponseEntity<List<ClienteDto>> getAllCliente() {
        List<ClienteDto> clienteDto = clienteService.getAll();
        return ResponseEntity.ok().body(clienteDto);
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDto> save(@Valid @RequestBody ClienteDto clienteDto) {
        ResponseEntity<ClienteResponseDto> save = clienteService.save(clienteDto);
        return new ResponseEntity<>(save.getBody(), save.getStatusCode());
    }

    @GetMapping("/{phone}")
    public ResponseEntity<GenericResponseDto<ClienteDto>> findByPhone(@PathVariable @NotNull String phone, UriComponentsBuilder uriComponentsBuilder) {
        Optional<ClienteDto> clienteByCelular = clienteService.getClienteByCelular(phone);
        final UriComponents uriComponents = uriComponentsBuilder
                .path("/api/customers/{phone}")
                .buildAndExpand(clienteByCelular.get().getCelular());
        final HttpHeaders headers = new HttpHeaders();
        headers.setLocation(uriComponents.toUri());
        headers.setContentType(MediaType.APPLICATION_JSON);
        return new ResponseEntity<>(new GenericResponseDto<>(true, String.format("Cliente encontrado con celular %s", phone), clienteByCelular.get())
                , headers, HttpStatus.OK);
    }

    @GetMapping("/email")
    public ResponseEntity<GenericResponseDto<Optional<ClienteDto>>> findByClienteEmail(@RequestParam String email) {
        Optional<ClienteDto> clienteDto = clienteService.getClienteByEmail(email);
        return new ResponseEntity<>(new GenericResponseDto<>(true, "Cliente encontrado", clienteDto), HttpStatus.OK);
    }

    @DeleteMapping
    public ResponseEntity<GenericResponseDto<String>> deleteClienteByCelular(@RequestParam String phone) {
        return clienteService.delete(phone) ?
                new ResponseEntity<>(new GenericResponseDto<>(true, String.format("Cliente eliminado con celular %s", phone), phone), HttpStatus.OK)
                : new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PatchMapping("/{celular}/status/{estado}")
    public ResponseEntity<String> updateStatusCliente(@PathVariable String celular, @PathVariable boolean estado) {
        clienteService.updateClienteStatus(celular, estado);
        return new ResponseEntity<>(String.format("Se le cambio el estado a %b con numero de celular %s", celular,estado), HttpStatus.OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GenericResponseDto<Map<String,Object>>> update(@Valid @RequestBody ClienteUpdateDto clienteDto,
                                    @PathVariable String id) {
        Optional<ClienteDto> update = clienteService.update(Long.parseLong(id), clienteDto);
        return new ResponseEntity<>(new GenericResponseDto<>(true,"correctly updated",Map.of("success",update)), HttpStatus.OK);

    }

}
