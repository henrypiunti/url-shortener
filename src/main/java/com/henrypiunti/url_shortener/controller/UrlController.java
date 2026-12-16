package com.henrypiunti.url_shortener.controller;

import com.henrypiunti.url_shortener.doc.UrlControllerDoc;
import com.henrypiunti.url_shortener.dto.CreateUrlDto;
import com.henrypiunti.url_shortener.dto.UrlResponseDto;
import com.henrypiunti.url_shortener.exception.NotFoundException;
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

import java.net.URI;

@RestController
@RequiredArgsConstructor
public class UrlController implements UrlControllerDoc {

    private final UrlService urlService;

    @PostMapping("/v1/urls")
    public ResponseEntity<UrlResponseDto> create(@Valid @RequestBody CreateUrlDto dto) {
        String shortUrl = urlService.create(dto.originalUrl());

        return ResponseEntity.status(HttpStatus.CREATED).body(new UrlResponseDto(shortUrl));
    }

    @GetMapping("/{code}")
    public ResponseEntity<Void> redirect(@PathVariable String code) throws NotFoundException {
        String originalUrl = urlService.getOriginalUrl(code);

        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create(originalUrl))
                .build();
    }
}
