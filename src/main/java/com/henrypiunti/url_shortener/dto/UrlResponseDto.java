package com.henrypiunti.url_shortener.dto;

import com.henrypiunti.url_shortener.service.ShortenedUrl;

public record UrlResponseDto(String originalUrl, String shortUrl) {

    public static UrlResponseDto from(ShortenedUrl url) {
        return new UrlResponseDto(url.originalUrl(), url.shortUrl());
    }
}
