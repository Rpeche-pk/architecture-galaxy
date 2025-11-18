package com.lrpa.app;

import com.lrpa.app.config.FirebaseProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableConfigurationProperties({FirebaseProperties.class})
@EnableJpaAuditing
//@ConfigurationPropertiesScan("com.lrpa.app.config.FirebaseProperties")
public class ZephyrCygnusApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(ZephyrCygnusApiApplication.class, args);
    }

}
