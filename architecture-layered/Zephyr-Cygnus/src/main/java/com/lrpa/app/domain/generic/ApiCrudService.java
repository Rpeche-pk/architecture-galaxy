package com.lrpa.app.domain.generic;

import com.lrpa.app.controller.dto.requestdto.PageableDto;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

import java.util.Collection;
import java.util.Optional;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.generic
 * @license Lrpa, zephyr cygnus
 * @since 9/9/2023
 */
public interface ApiCrudService<T,E,A,ID> {

    E create (T data);
    Page<E> getAll(A pageable);
    Optional<E> getById(ID id);
    E update(ID id,T data);
    void delete(ID id);
}
