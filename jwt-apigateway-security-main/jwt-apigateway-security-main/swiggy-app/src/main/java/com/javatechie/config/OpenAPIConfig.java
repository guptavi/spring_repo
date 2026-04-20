package com.javatechie.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "My Spring Boot 4 API",
                version = "1.0",
                description = "API documentation for Spring Boot 4 Application",
                contact = @Contact(
                        name = "Support",
                        email = "support@example.com"
                )
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local"),
                @Server(url = "https://prod.example.com", description = "Production")
        }
)
public class OpenAPIConfig {
}
