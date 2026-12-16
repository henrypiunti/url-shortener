package com.henrypiunti.url_shortener.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.URL;

public record CreateUrlDto(
        @Schema(example = "https://www.google.com/search?q=spring+boot")
        @NotBlank(message = "URL is required")
        @Size(max = 2048, message = "URL must be at most 2048 characters long")
        @URL(message = "URL is invalid")
        String originalUrl
) {
}
