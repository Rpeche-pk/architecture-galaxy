package com.lrpa.app.domain.usecase;

import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.controller.dto.requestdto.ProductoDto;
import com.lrpa.app.controller.dto.responsedto.ProductResponseDto;
import com.lrpa.app.domain.generic.ApiCrudService;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

//<T,E,A>
public interface ProductService extends ApiCrudService<ProductoDto, ProductResponseDto, PageableDto,Long> {

    ProductResponseDto addProductWithImages(List<MultipartFile> files, ProductoDto productoDto);
    ProductResponseDto updateProductWithImages(ProductoDto data, List<MultipartFile> images);

}
