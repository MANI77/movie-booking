package com.example.moviebooking.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(title = "Movie Booking API", version = "v1", description = "APIs for browsing shows and booking tickets"))
/**
 * Empty configuration class used to supply API meta‑data for Swagger.
 */
public class OpenApiConfig {
    // No additional beans required; springdoc auto-scans controllers
}
