package com.lrpa.app.persistance.mapper;

import com.lrpa.app.controller.dto.responsedto.ImageResponseDto;
import com.lrpa.app.persistance.entity.Image;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.mapper
 * @license Lrpa, zephyr cygnus
 * @since 9/9/2023
 */
@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ImageMapper {

    List<ImageResponseDto> toImageListDto(List<Image> image);
    List<Image> toImageEntityDto(List<ImageResponseDto> responseDtoList);

}
