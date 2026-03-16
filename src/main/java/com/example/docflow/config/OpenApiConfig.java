package com.example.docflow.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Docflow API",
                version = "v1",
                description = "Versioned REST API for document workflow and customer onboarding",
                contact = @Contact(name = "Docflow Team")
        ),
        servers = @Server(url = "http://localhost:8080", description = "Local environment")
)
public class OpenApiConfig {
}
