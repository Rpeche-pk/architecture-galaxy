package com.lrpa.app.persistance.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.UuidGenerator;

import java.util.UUID;

import static java.util.Objects.nonNull;

/**
 * @author ROMULO
 * @package com.lrpa.app.persistance.entity
 * @license Lrpa, zephyr cygnus
 * @since 7/9/2023
 */

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Builder
public class Image {
    @Id
    @GeneratedValue(generator = "uuid")
    //@GeneratedValue(strategy = GenerationType.UUID)
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    //@UuidGenerator
    private String id;

    @Column(name = "file_name", updatable = true)
    private String fileName;

    @Column(name = "file_type", updatable = true)
    private String fileType;

    @Column(name = "url_image", updatable = true)
    private String urlImage;

    public boolean isValidImage() {
        return nonNull(urlImage) && nonNull(fileName);
    }
//    @Lob
//    @Column(name = "imagen", nullable = false, updatable = true)
//    private byte[] fileData;


}
