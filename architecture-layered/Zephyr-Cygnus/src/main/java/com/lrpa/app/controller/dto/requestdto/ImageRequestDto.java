package com.lrpa.app.controller.dto.requestdto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestdto
 * @license Lrpa, zephyr cygnus
 * @since 15/9/2023
 */

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Setter
public class ImageRequestDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @JsonIgnore
    private String id;
    private String fileName;
    private String fileType;
    private String urlImage;
}
