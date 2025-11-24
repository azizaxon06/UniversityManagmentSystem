package com.example.UniversityManagmentSystem.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI universityOpenAPI() {
        return new OpenAPI()
                .components(new Components())
                .info(new Info()
                        .title("University Management System API")
                        .description("Spring Boot REST API for University Management System")
                        .version("1.0")
                        .contact(new Contact()
                                .name("Your Name")
                                .email("youremail@example.com")
                        )
                );
    }
}
