package com.lrpa.app.controller.rest;

import com.lrpa.app.controller.dto.requestdto.CategoriaDto;
import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.controller.dto.responsedto.CategoriaResponseDto;
import com.lrpa.app.controller.dto.responsedto.GenericResponseDto;
import com.lrpa.app.domain.usecase.CategoriaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.springframework.http.HttpStatus.*;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.rest
 * @license Lrpa, zephyr cygnus
 * @since 24/9/2023
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("v1/api/categories")
public class CategoriaRest {
    private final CategoriaService<CategoriaDto, CategoriaResponseDto, PageableDto,Long> categoriaService;

    @PostMapping
    public ResponseEntity<String> saveCategory(@Valid @RequestBody CategoriaDto categoriaDto){
        CategoriaResponseDto response = categoriaService.create(categoriaDto);
        String uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/")
                .path("{id}").buildAndExpand(response.getId()).toUriString();
        return ResponseEntity.status(CREATED).body(uri);
    }

    //@PageableDefault(size = 5)
    @GetMapping("/")
    public ResponseEntity<List<CategoriaResponseDto>> findAllCategory(@RequestParam(value = "page", defaultValue = "0") Integer page,
                                                                      @RequestParam(value = "size", defaultValue = "4") Integer size,
                                                                      @RequestBody PageableDto pageableDto) {
        pageableDto.setPage(page);
        pageableDto.setSize(size);
        Page<CategoriaResponseDto> all = categoriaService.getAll(pageableDto);
        return new ResponseEntity<>(all.getContent(), OK);
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<GenericResponseDto<CategoriaResponseDto>> getById(@PathVariable Long id) {
        Optional<CategoriaResponseDto> byId = categoriaService.getById(id);
        return new ResponseEntity<>(new GenericResponseDto<>(true, "Categoría encontrada!", byId.get()), OK);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<GenericResponseDto<Map<String, String>>> update(@PathVariable Long id, @Valid @RequestBody CategoriaDto data) {
        CategoriaResponseDto update = categoriaService.update(id, data);
        Map<String, String> content = Map.of("name", update.getNombre(), "Description", update.getDescripcion());
        return new ResponseEntity<>(new GenericResponseDto<>(true, "Actualizado correctamente", content), OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        categoriaService.delete(id);
        return ResponseEntity.status(NO_CONTENT).build();
    }

    @GetMapping("/{name}")
    public ResponseEntity<CategoriaResponseDto> findNameCategoryByName(@PathVariable String name) {
        return ResponseEntity.ok().body(categoriaService.findNameCategoryByName(name));
    }

    //? Para manejar consultas dinamicas parametrizadas cuando envian uno dos o tres parametros
    /*@PersistenceContext
    private EntityManager em;

    public List<Producto> consultar(String nombre, BigDecimal precio, LocalDate fecha){
        StringBuilder jpql= new StringBuilder("SELECT p FROM producto p WHERE 1=1 ");
        if (Objects.nonNull(nombre) && !nombre.isBlank()) jpql.append("AND p.nombre=:nombre");
        if (Objects.nonNull(precio) && !precio.equals(BigDecimal.ZERO)) jpql.append("AND p.precio):precio");

        TypedQuery<Producto> query = em.createQuery(jpql.toString(),Producto.class);
        if (Objects.nonNull(nombre) && !nombre.isBlank()) query.setParameter("nombre",nombre);
        // ASI POR CADA PARAMETRO DE LA CONSULTA
       return query.getResultList();

    }*/

}
