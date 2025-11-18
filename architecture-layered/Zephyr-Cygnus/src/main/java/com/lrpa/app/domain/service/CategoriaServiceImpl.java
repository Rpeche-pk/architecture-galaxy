package com.lrpa.app.domain.service;

import com.lrpa.app.controller.dto.requestdto.CategoriaDto;
import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.controller.dto.responsedto.CategoriaResponseDto;
import com.lrpa.app.domain.generic.impl.ApiServiceImpl;
import com.lrpa.app.domain.usecase.CategoriaService;
import com.lrpa.app.exception.GenericException;
import com.lrpa.app.exception.ResourceNotFoundException;
import com.lrpa.app.persistance.entity.CategoriaProducto;
import com.lrpa.app.persistance.mapper.CategoriaMapper;
import com.lrpa.app.persistance.repository.CategoriaProductoRepository;
import com.lrpa.app.utils.Utility;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.service
 * @license Lrpa, zephyr cygnus
 * @since 19/9/2023
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class CategoriaServiceImpl extends ApiServiceImpl<CategoriaDto, CategoriaResponseDto, PageableDto,Long> implements CategoriaService<CategoriaDto, CategoriaResponseDto, PageableDto,Long> {

    private final CategoriaMapper categoriaMapper;
    private final CategoriaProductoRepository categoriaProductoRepository;
    private final Utility utility;
    //private static final String auth= System.getenv("secret");

    @Override
    @Transactional
    public CategoriaResponseDto create(CategoriaDto data) {
        CategoriaProducto categoriaProducto = categoriaProductoRepository.save(categoriaMapper.toCategoriaEnity(data));
        return categoriaMapper.toCategoriaResponseDto(categoriaProducto);
    }

    @Override
    public Page<CategoriaResponseDto> getAll(PageableDto pageable) {
        Pageable page = utility.setPageable(pageable);
        return categoriaProductoRepository.findAll(page)
                .map(categoriaMapper::toCategoriaResponseDto);
    }

    @Override
    public Optional<CategoriaResponseDto> getById(@NotEmpty(message = "no puede ser vacío.") Long id) {
        String message = new StringBuilder().append("La categoría con ").append(id).append(" no existe en la base de datos.").toString();
        CategoriaProducto categoriaProducto = categoriaProductoRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(message));
        return Optional.ofNullable(categoriaMapper.toCategoriaResponseDto(categoriaProducto));
    }

    @Override
    public CategoriaResponseDto update(@NotBlank(message = "El campo id no puede estar vacío") Long id, CategoriaDto data) {
        String message = String.format("La categoria con id %d no existe", id);
        Function<CategoriaDto, CategoriaProducto> function = categoriaDto -> categoriaProductoRepository.findById(id).orElseThrow(() -> new GenericException(message, HttpStatus.NOT_FOUND));
        CategoriaProducto categoriaProducto = function.apply(data);
        CategoriaProducto updateCategoria = categoriaProductoRepository.save(categoriaProducto.updateCategoria(data));
        return categoriaMapper.toCategoriaResponseDto(updateCategoria);

    }

    @Override
    public void delete(Long id) {
        if (Objects.isNull(id)) throw new GenericException("El id no puede ser vacío", HttpStatus.BAD_REQUEST);
        CategoriaProducto categoria = getCategoria(id);
        categoriaProductoRepository.delete(categoria);
    }

    private CategoriaProducto getCategoria(@NotNull(message = "no puede ser vacío.") Long id) {
        Optional<CategoriaProducto> categoriaProducto = categoriaProductoRepository.findById(id);
        if (categoriaProducto.isEmpty()) {
            throw new EntityNotFoundException("La categoria no existe");
        }
        return categoriaProducto.get();
    }

    //?Aqui uso programacion funcional encadenando la interface Function con el metodo andThen
    @Override
    public CategoriaResponseDto findNameCategoryByName(@NotBlank(message = "no puede estar vacío") String name) {
        Function<String, Optional<CategoriaProducto>> function = categoriaProductoRepository::findNameCategoryByName;
        Function<Optional<CategoriaProducto>, CategoriaResponseDto> function1 = categoriaProducto -> {
            if (categoriaProducto.isEmpty()) throw new ResourceNotFoundException("El recurso no existe con valor: ", name);
            return categoriaMapper.toCategoriaResponseDto(categoriaProducto.get());
        };
        Function<String, CategoriaResponseDto> categoriaFunction = function.andThen(function1);

        return categoriaFunction.apply(name);
    }
}
