package com.henrypiunti.url_shortener.controller;

import com.henrypiunti.url_shortener.dto.CreateUrlDto;
import com.henrypiunti.url_shortener.dto.UrlResponseDto;
import com.henrypiunti.url_shortener.service.ShortenedUrl;
import com.henrypiunti.url_shortener.service.UrlService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class UrlController {

    private final UrlService urlService;

    @PostMapping("/v1/urls")
    public ResponseEntity<UrlResponseDto> create(@Valid @RequestBody CreateUrlDto dto) {
        ShortenedUrl shortenedUrl = urlService.create(dto.originalUrl());

        return ResponseEntity.status(HttpStatus.CREATED).body(UrlResponseDto.from(shortenedUrl));
    }

    @GetMapping("/{prefixo}")
    public void get(@PathVariable String prefixo) {
    }
}
