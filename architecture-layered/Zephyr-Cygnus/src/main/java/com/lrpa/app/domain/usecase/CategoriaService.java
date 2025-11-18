package com.lrpa.app.domain.usecase;

import com.lrpa.app.domain.generic.ApiCrudService;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.usecase
 * @license Lrpa, zephyr cygnus
 * @since 24/9/2023
 */
public interface CategoriaService<T, E, A,ID> extends ApiCrudService<T, E, A,ID> {
    E findNameCategoryByName(String name);
}
