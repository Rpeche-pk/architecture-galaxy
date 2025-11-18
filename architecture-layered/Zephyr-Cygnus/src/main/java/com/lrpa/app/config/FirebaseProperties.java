package com.lrpa.app.config;

import com.google.api.client.util.Value;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

/*
 * @author ROMULO
 * @package com.lrpa.app.config
 * @license Lrpa, zephyr cygnus
 * @since 10/9/2023
 */

/**
 * Nota: Si no usamos @Configuration en el POJO, entonces necesitamos agregar
 * //@EnableConfigurationProperties(ConfigProperties.class) en la clase de
 * aplicación principal de Spring para enlazar las propiedades en el POJO:
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ConfigurationProperties(prefix = "firebase")
public class FirebaseProperties {

    private String bucketName;
    private String accountKey;
    private String urlImageFirebase;

}


