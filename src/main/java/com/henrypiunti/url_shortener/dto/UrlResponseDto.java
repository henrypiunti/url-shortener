package com.henrypiunti.url_shortener.dto;

import io.swagger.v3.oas.annotations.media.Schema;

public record UrlResponseDto(
        @Schema(example = "http://localhost:8080/1")
        String shortUrl
) {
}
