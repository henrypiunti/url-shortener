package com.henrypiunti.url_shortener.service;

import com.henrypiunti.url_shortener.entity.Url;
import com.henrypiunti.url_shortener.repository.UrlRepository;
import com.henrypiunti.url_shortener.util.Base62;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class UrlService {

    private final UrlRepository urlRepository;
    private final String baseUrl;

    public UrlService(UrlRepository urlRepository, @Value("${app.base-url}") String baseUrl) {
        this.urlRepository = urlRepository;
        this.baseUrl = baseUrl;
    }

    public ShortenedUrl create(String originalUrl) {
        Url url = urlRepository.findByOriginalUrl(originalUrl)
                .orElseGet(() -> urlRepository.save(Url.builder().originalUrl(originalUrl).build()));

        String code = Base62.encode(url.getId());

        String shortUrl = baseUrl + "/" + code;

        return new ShortenedUrl(url.getOriginalUrl(), shortUrl);
    }
}
