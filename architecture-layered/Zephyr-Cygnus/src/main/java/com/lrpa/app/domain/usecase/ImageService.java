package com.lrpa.app.domain.usecase;

import com.lrpa.app.controller.dto.responsedto.ImageResponseDto;
import com.lrpa.app.exception.handlefirebase.FileSizeLimitExceededException;
import com.lrpa.app.exception.handlefirebase.InvalidFileFormatException;
import org.springframework.core.io.Resource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Objects;

/**
 * @author ROMULO
 * @package com.lrpa.app.domain.useCase
 * @license Lrpa, zephyr cygnus
 * @since 7/9/2023
 */
public interface ImageService {

    ResponseEntity<?> generateImage(String fileImage);
    List<ImageResponseDto> uploadImages(List<MultipartFile> files);
    String saveImageToDb(MultipartFile archivo);

    default String validateFileSizeAndFormat(MultipartFile archivo) {
        long fileSize = archivo.getSize();
        long maxSize = (long) (8 * Math.pow(1_024,2));
        String fileType = Objects.requireNonNull(archivo.getOriginalFilename()).toLowerCase();
        if (fileSize > maxSize) throw new FileSizeLimitExceededException("El archivo no debe ser grande máximo 8mb");
        if (!fileType.endsWith(".jpeg")
                && !fileType.endsWith(".png")
                && !fileType.endsWith(".jpg")) throw new InvalidFileFormatException("El archivo debe ser tipo image/jpg o image/png");
        return fileType;
    }


}
