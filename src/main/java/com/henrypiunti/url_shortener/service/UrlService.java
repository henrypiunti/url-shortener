package com.henrypiunti.url_shortener.service;

import com.henrypiunti.url_shortener.entity.UrlEntity;
import com.henrypiunti.url_shortener.exception.NotFoundException;
import com.henrypiunti.url_shortener.repository.UrlRepository;
import com.henrypiunti.url_shortener.util.Base62;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final String baseUrl;

    public UrlService(UrlRepository urlRepository, @Value("${app.base-url}") String baseUrl) {
        this.urlRepository = urlRepository;
        this.baseUrl = baseUrl;
    }

    public String create(String originalUrl) {
        UrlEntity urlEntity = urlRepository.findByOriginalUrl(originalUrl)
                .orElseGet(() -> urlRepository.save(UrlEntity.builder().originalUrl(originalUrl).build()));

        String code = Base62.encode(urlEntity.getId());

        return baseUrl + "/" + code;
    }

    @Cacheable(cacheNames = "urls", key = "#code")
    public String getOriginalUrl(String code) throws NotFoundException {
        return Base62.decode(code)
                .flatMap(urlRepository::findById)
                .map(UrlEntity::getOriginalUrl)
                .orElseThrow(() -> new NotFoundException("URL not found"));
    }
}
