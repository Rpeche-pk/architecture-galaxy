package com.lrpa.app.controller.dto.responsedto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.*;

import java.io.Serial;
import java.io.Serializable;

/**
 * @author ROMULO
 * @package com.lrpa.app.controller.dto.requestDto
 * @license Lrpa, zephyr cygnus
 * @since 8/9/2023
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Builder
@JsonPropertyOrder({ "url","filename", "type" })
public class ImageResponseDto implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;
    @JsonProperty("filename")
    private String fileName;
    @JsonProperty("type")
    private String fileType;
    @JsonProperty("url")
    private String urlImage;

}
