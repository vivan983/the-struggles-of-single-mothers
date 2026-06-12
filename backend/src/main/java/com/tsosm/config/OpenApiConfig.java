package com.tsosm.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI tsosmOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("The Struggles of Single Mothers - API")
                        .description("REST API for TSOSM storytelling and podcast platform")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("TSOSM Team")
                                .email("hello@tsosm.org"))
                        .license(new License()
                                .name("Private License")
                                .url("https://tsosm.org")))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Authentication"))
                .components(new Components()
                        .addSecuritySchemes("Bearer Authentication", new SecurityScheme()
                                .name("Bearer Authentication")
                                .type(SecurityScheme.Type.HTTP)
                                .scheme("bearer")
                                .bearerFormat("JWT")
                                .description("Enter JWT token")));
    }
}
