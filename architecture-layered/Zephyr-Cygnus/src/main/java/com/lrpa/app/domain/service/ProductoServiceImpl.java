package com.lrpa.app.domain.service;

import com.google.common.base.Strings;
import com.lrpa.app.controller.dto.requestdto.PageableDto;
import com.lrpa.app.controller.dto.requestdto.ProductoDto;
import com.lrpa.app.controller.dto.responsedto.ImageResponseDto;
import com.lrpa.app.controller.dto.responsedto.ProductResponseDto;
import com.lrpa.app.domain.generic.impl.ApiServiceImpl;
import com.lrpa.app.domain.usecase.FirebaseService;
import com.lrpa.app.domain.usecase.ProductService;
import com.lrpa.app.exception.DuplicateEntityException;
import com.lrpa.app.exception.GenericException;
import com.lrpa.app.exception.ResourceNotFoundException;
import com.lrpa.app.persistance.entity.CategoriaProducto;
import com.lrpa.app.persistance.entity.Image;
import com.lrpa.app.persistance.entity.Producto;
import com.lrpa.app.persistance.enums.EstadoProducto;
import com.lrpa.app.persistance.mapper.ImageMapper;
import com.lrpa.app.persistance.mapper.ProductoMapper;
import com.lrpa.app.persistance.repository.CategoriaProductoRepository;
import com.lrpa.app.persistance.repository.ImageRepository;
import com.lrpa.app.persistance.repository.PedidoRepository;
import com.lrpa.app.persistance.repository.ProductoRepository;
import com.lrpa.app.utils.Utility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.service
 * @license Lrpa, zephyr cygnus
 * @since 6/9/2023
 */
@Service
@Slf4j
@RequiredArgsConstructor
public class ProductoServiceImpl extends ApiServiceImpl<ProductoDto, ProductResponseDto, PageableDto, Long> implements ProductService {
    private final PedidoRepository pedidoRepository;
    private final ProductoRepository productoRepository;
    private final CategoriaProductoRepository categoryRepository;
    private final ProductoMapper productoMapper;
    private final FirebaseService firebaseServiceImpl; //? escribe el nombre de la implementación en vez de estar poniendo @Qualifier("imageServiceImpl")
    private final ImageMapper imageMapper;
    private final Utility utility;
    private final ImageRepository imageRepository;

    private final String STATUS = "status";
    private final String MESSAGE = "message";

    @Override
    @Transactional
    public ProductResponseDto create(ProductoDto productoDto) {
        Producto productoSave;
        Producto filtro = productoRepository.findById(productoDto.getId()).orElse(null);
        if (filtro!=null) throw new DuplicateEntityException("Oops el producto ya existe");
        //reemplazar filtro!=null
        productoSave = Optional.of(productoDto)
                .map(productoMapper::toProductEntity)
                .map(productoRepository::save)
                .orElseThrow(() -> new GenericException("Oops ocurrió un error. Ya existe!!", HttpStatus.BAD_REQUEST));
        return productoMapper.toProductDto(productoSave);

    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductResponseDto> getAll(PageableDto pageableDto) {
        Pageable pageable = utility.setPageable(pageableDto);
        Page<Producto> products = productoRepository.findAllByEstado(EstadoProducto.AVAILABLE, pageable);
        Predicate<Producto> predicate = Producto::isStatus;
        List<ProductResponseDto> responseDtoList = products.getContent().stream()
                .filter(predicate)
                .map(productoMapper::toProductDto)
                .toList();
        return new PageImpl<>(responseDtoList);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ProductResponseDto> getById(Long id) {
        String sb = "El producto con id " + id + " no existe!";
        if (Objects.isNull(id)) throw new GenericException("El id no puede estar en blanco", HttpStatus.BAD_REQUEST);
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(sb));
        if (!producto.isStatus()) throw new GenericException("El producto no existe en la base de datos",HttpStatus.NOT_FOUND);
        return Optional.ofNullable(productoMapper.toProductDto(producto));
    }

    @Override
    public ProductResponseDto update(Long id, ProductoDto data) {
        return null;
    }

    @Override
    public void delete(Long id) {
        if (Objects.isNull(id)) throw new GenericException("El campo id no puede ser vacío", HttpStatus.BAD_REQUEST);
        Optional<Producto> producto = productoRepository.findById(id);
        if (producto.isEmpty() || !producto.get().isStatus())
            throw new ResourceNotFoundException("No fue encontrado el producto", "id", id);
        this.deleteProduct(producto);
    }

    private void deleteProduct(Optional<Producto> product) {
        if (product.isPresent()) {
            Producto producto = product.get();
            producto.setStatus(false);
        }
    }


    @Override
    @Transactional
    public ProductResponseDto addProductWithImages(List<MultipartFile> files, ProductoDto productoDto) {
        Producto productSave;

        getByIdIfExist(productoDto);
        List<ImageResponseDto> imageResponseDtos = firebaseServiceImpl.uploadImages(files);
        List<Image> images = imageMapper.toImageEntityDto(imageResponseDtos);
        Producto productEntity = productoMapper.toProductEntity(productoDto);
        productEntity.setImagenes(images);

        productSave = productoRepository.save(productEntity);

        return productoMapper.toProductDto(productSave);
    }

    //? validamos el product que tenga categoria y que su id no exista en base de datos
    private void getByIdIfExist(ProductoDto productoDto) {
        Long idCategoria = productoDto.getCategoriaProducto();
        Producto filtro = productoRepository.findById(productoDto.getId()).orElse(null);
        CategoriaProducto categoriaProducto = categoryRepository.findById(idCategoria).orElse(null);
        if (!Objects.isNull(filtro)) throw new DuplicateEntityException("Oops el producto ya existe");
        if (Objects.isNull(categoriaProducto))
            throw new ResourceNotFoundException("La categoria con id ", idCategoria.toString().concat(" no existe"));
    }

    @Override
    @Transactional
    @Modifying
    public ProductResponseDto updateProductWithImages(ProductoDto data, List<MultipartFile> images) {

        // * verificamos que la imagen concuerde con la cantidad de codigos a actualizar
        if (data.getImageId().size() != images.size()) {
            //?si no son del mismo tamaño
            throw new GenericException("Tanto la cantidad de id ingresados debe ser igual a images por actualizar", HttpStatus.BAD_REQUEST);
        }
        // * Validamos de forma manual que el dto no venga solo vacío
        Map<String, Object> validedDataDto = this.validDataDto(data);
        String message = (String) validedDataDto.get(MESSAGE);
        Boolean status = (Boolean) validedDataDto.get(STATUS);
        if (Boolean.TRUE.equals(status)) throw new GenericException(message, HttpStatus.BAD_REQUEST);

        List<ImageResponseDto> imageResponseDto;
        List<Image> imageEntityDto;
        Function<ProductoDto, Optional<Producto>> productId = updateDto -> productoRepository.findById(updateDto.getId());
        Producto producto = productId.apply(data).orElse(null);
        if (Objects.isNull(producto)) {
            throw new ResourceNotFoundException("No se posible encontrar el producto, ingrese un id válido");
        }

        if (Objects.isNull(data.getImageId()) || images.isEmpty()) {
            Producto producto1 = producto.updateProducto(data);
            productoRepository.saveAndFlush(producto1);
            return productoMapper.toProductDto(producto1);
        }

        //? PUEDE SER UNA MANERA MAS SIMPLIFICA
        /*List<String> imagesDbId = producto.getImagenes()
                .stream()
                .map(image -> image.getId().toString())
                .toList();
        List<String> dataImageId = data.getImageId();

        List<String> idImageActualizar = imagesDbId.stream()
                .filter(imgdb->!dataImageId.contains(imgdb))
                .toList();
        idImageActualizar.forEach(imageRepository::deleteById);*/

        // * Eliminacion de las imagenes asociadas al producto en base de datos
        List<Image> listRemoveImages = deleteImagesDb(data, producto);

        // ? ELIMINA DE FIREBASE LAS IMAGENES QUE SE VAN A ACTUALIZAR
        listRemoveImages.forEach(image -> {
            log.info("dentro del for each de eliminar archivo en firebase {}", image.getId());
            log.info("dentro del for each de eliminar archivo en firebase {}", image.getFileName());
            firebaseServiceImpl.deleteImageFirebase(image.getFileName());
        });


        //? asociamos la imagen al producto y guardamos en la base de datos
        Producto productEntity = producto.updateProducto(data);

        // * guardamos las imagenes en firebase retorna una lista de imagenes dto (url,filename,tipo)
        imageResponseDto = firebaseServiceImpl.uploadImages(images);
        imageEntityDto = imageMapper.toImageEntityDto(imageResponseDto);
        productEntity.setImagenes(imageEntityDto);
        productoRepository.saveAndFlush(productEntity);

        return productoMapper.toProductDto(productEntity);

    }

    private List<Image> deleteImagesDb(ProductoDto data, Producto producto) {
        List<Image> listImage = new ArrayList<>(); //?guardamos las imagenes pedidas del dto a actualizar
        List<Image> listRemoveImages = new ArrayList<>();
        for (String imageId : data.getImageId()) {
            Optional<Image> imageEntity = imageRepository.findById(imageId);
            if (imageEntity.isPresent()) {
                log.info("Encontrado : " + imageEntity.get().getId());
                listImage.add(imageEntity.get());
            }
        }
        for (Image imageDb : producto.getImagenes()) {
            if (listImage.contains(imageDb)) {
                log.info("Eliminado : " + imageDb.getId());
                listRemoveImages.add(imageDb);
            }
        }
        imageRepository.deleteAll(listRemoveImages);
        return listRemoveImages;
    }

    private Map<String, Object> validDataDto(ProductoDto data) {
        if (Objects.isNull(data.getCategoriaProducto()))
            return Map.of(STATUS, Boolean.TRUE, MESSAGE, "El campo estado no puede estar vacío.");
        if (Objects.isNull(data.getPrecio()))
            return Map.of(STATUS, Boolean.TRUE, MESSAGE, "El campo precio no puede estar vacío.");
        if (Strings.isNullOrEmpty(data.getEstado()))
            return Map.of(STATUS, Boolean.TRUE, MESSAGE, "El campo estado no puede estar vacío.");

        return Map.of(STATUS, !StringUtils.hasText(data.getNombre()), MESSAGE, "El campo nombre no puede estar vacío.");
    }


}
