package com.lrpa.app.controller.rest;

import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.controller.dto.requestdto.ProductoDto;
import com.lrpa.app.controller.dto.responsedto.GenericResponseDto;
import com.lrpa.app.controller.dto.responsedto.ProductResponseDto;
import com.lrpa.app.domain.service.ProductoServiceImpl;
import com.lrpa.app.domain.usecase.FirebaseService;
import com.lrpa.app.domain.usecase.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.springframework.http.HttpStatus.*;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller
 * @license Lrpa, zephyr cygnus
 * @since 9/9/2023
 */
@RequiredArgsConstructor
@RestController
@RequestMapping("v1/api/products")
public class ProductRest {

    private final ProductService productService;
    private final FirebaseService firebaseServiceImpl;

    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAllProducts(
            @RequestParam(value = "page",defaultValue = "0") Integer page,
            @RequestParam(value = "size",defaultValue = "4") Integer size,
            PageableDto pageableDto){
        pageableDto.setPage(page);
        pageableDto.setSize(size);
        return new ResponseEntity<>(productService.getAll(pageableDto), OK);
    }


    @PostMapping(value = "/")
    public ResponseEntity<Map<String, Object>> addProductWithImages(@RequestPart("file") List<MultipartFile> files,// * al usar @REQUESTPART NO SE PUEDE USAR @Valid
                                                                     @RequestPart("product") ProductoDto productoDto) {
        ProductResponseDto productResponseDto = productService.addProductWithImages(files, productoDto);
        // *me da la ubicación de cada imagen de mi servidor local
        /*List<String> locations = new ArrayList<>();
        productResponseDto.getImagenes().forEach(image ->
                locations.add(ServletUriComponentsBuilder.fromCurrentRequest()
                        .path("{image}").buildAndExpand(image.getFileName()).toUriString())
        );*/
        return new ResponseEntity<>(Map.of("data", productResponseDto), OK);
    }

    @GetMapping(value = "/{filename:.+}", produces = {MediaType.IMAGE_JPEG_VALUE, MediaType.IMAGE_PNG_VALUE})
    public ResponseEntity<Object> viewImage(@PathVariable String filename) {
        ResponseEntity<?> resourceResponseEntity = firebaseServiceImpl.generateImage(filename);
        return new ResponseEntity<>(resourceResponseEntity.getBody(),resourceResponseEntity.getHeaders(), resourceResponseEntity.getStatusCode());
    }

    @PatchMapping("/")
    public ResponseEntity<GenericResponseDto<String>> updateProductImages(@RequestPart(value = "file" ,required = false) List<MultipartFile> files,
                                           @RequestPart("product") ProductoDto productoDto){
        ProductResponseDto responseDto = productService.updateProductWithImages(productoDto, files);
        return new ResponseEntity<>(new GenericResponseDto<>(Boolean.TRUE,"Producto actualizado!!",responseDto.getNombre()), OK);
    }

    @GetMapping("{id}")
    public ResponseEntity<?> getById(@PathVariable Long id){
        Optional<ProductResponseDto> byId = productService.getById(id);
        return ResponseEntity.status(OK).body(byId.get());
    }
}



