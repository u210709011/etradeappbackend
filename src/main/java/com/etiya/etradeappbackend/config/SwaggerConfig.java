package com.etiya.etradeappbackend.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.List;

/**
 * SwaggerConfig - Swagger/OpenAPI configuration
 *
 * @author Senior Java Developer
 * @version 1.0
 * @since 2026-06-17
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Development Server"),
                        new Server()
                                .url("http://localhost:9090")
                                .description("Staging Server")
                ))
                .info(new Info()
                        .title("E-Ticaret API")
                        .version("1.0.0")
                        .description("E-Ticaret Uygulaması REST API Dokümantasyonu")
                        .contact(new Contact()
                                .name("Etiya Akademi")
                                .email("info@etiya.com")
                                .url("https://www.etiya.com"))
                );
    }
}
