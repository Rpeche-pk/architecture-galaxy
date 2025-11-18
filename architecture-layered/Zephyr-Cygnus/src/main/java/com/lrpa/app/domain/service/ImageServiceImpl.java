package com.lrpa.app.domain.service;

import com.lrpa.app.controller.dto.responsedto.ImageResponseDto;
import com.lrpa.app.domain.usecase.ImageService;
import com.lrpa.app.persistance.entity.Image;
import com.lrpa.app.persistance.mapper.ImageMapper;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.service
 * @license Lrpa, zephyr cygnus
 * @since 8/9/2023
 */

@Service
@RequiredArgsConstructor
@Slf4j
public class ImageServiceImpl implements ImageService {

    @Value("${path.directory.image}")
    private String DIRECTORIO_UPLOAD;
    private final ImageMapper imageMapper;

    @PostConstruct
    public void init() throws IOException {
        Path rootLocation = Paths.get(DIRECTORIO_UPLOAD);
        Files.createDirectories(rootLocation);
    }

    /**
     *  ? METODO PARA VISUALIZAR UNA IMAGEN DE MI LOCAL, DONDE LE MANDO EL NOMBRE DE LA IMGAGEN
     *  ? UTILIZO Header para visualizar la imagen ademas de manejar el resource
     * @param fileImage String nombre imagen
     * @return ResponseEntity<Resource>
     */
    @Override
    public ResponseEntity<Resource> generateImage(String fileImage) {
        Path rutaImagen = this.getPath(fileImage);
        Resource resource ;
        String mimeType;
        String fileName;
        try {
            resource = new UrlResource(rutaImagen.toUri());
            fileName= resource.getFilename();

            if (!resource.exists() && !resource.isReadable()) {
                rutaImagen = Paths.get("src/main/resources/static").resolve("not_found.png").toAbsolutePath();
                resource = new UrlResource((rutaImagen.toUri()));
                fileName= resource.getFilename();
                log.error("Se cargo la imagen por defecto: " +  fileName);
                HttpHeaders headers = new HttpHeaders();
                headers.add(HttpHeaders.CONTENT_DISPOSITION,"attachment; filename = "+ fileName);
                return new ResponseEntity<>(resource,headers, HttpStatus.NOT_FOUND);
            }
            // ? retrona un string de tipo mimeType ose image/png o txt/plain ,para archivos remotos
            mimeType = Files.probeContentType(Path.of(resource.getFile().getPath()));
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(mimeType))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename = " + fileName)
                    .body(resource);

        } catch (IOException e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "HTTP Status will be NOT FOUND (CODE 404)\n");
        }
    }

    @Override
    public List<ImageResponseDto> uploadImages(List<MultipartFile> files) {
        if (files.isEmpty()) throw new RuntimeException("");
        String archivo;
        Image imagen;
        ArrayList<Image> images = new ArrayList<>();
        for (MultipartFile file : files) {
            archivo = this.saveImageToDb(file);
            imagen = Image.builder()
                    .fileName(archivo)
                    .fileType(file.getContentType())
                    .build();
            images.add(imagen);
        }
        log.warn("Array de imagenes creada aun no guardadas total -" + images.size());

        return imageMapper.toImageListDto(images);
    }

    // * PERMITE GUARDAR LA IMAGEN EN MI SERVIDOR LOCAL, USANDO Try with resource
    @Override
    public String saveImageToDb(MultipartFile archivo) {
        try {
            String fileType = validateFileSizeAndFormat(archivo);

            String nombreArchivo = UUID.randomUUID() + "_" + fileType.replace(" ", ""); //nombre del archivo original con su extension
            Path rutaArchivo = this.getPath(nombreArchivo);
            log.info("Ruta del archivo {} creado!", rutaArchivo);
            try (InputStream inputStream = archivo.getInputStream()) {
                Files.copy(inputStream, rutaArchivo);
            }

            return nombreArchivo;
        } catch (IOException e) {
            throw new RuntimeException("Ocurrio un problema al guardar el archivo " + archivo.getOriginalFilename());
        }
    }

    private Path getPath(String nombreArchivo) {
        return Paths.get(DIRECTORIO_UPLOAD).resolve(nombreArchivo).toAbsolutePath();
    }
}
