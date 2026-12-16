package com.henrypiunti.url_shortener.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(info = @Info(
        title = "URL Shortener API",
        description = "Generates short URLs and redirects to the original URL",
        version = "v1"
))
public class OpenApiConfig {
}
