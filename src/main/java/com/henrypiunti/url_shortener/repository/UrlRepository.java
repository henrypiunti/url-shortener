package com.henrypiunti.url_shortener.repository;

import com.henrypiunti.url_shortener.entity.UrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UrlRepository extends JpaRepository<UrlEntity, Long> {

    Optional<UrlEntity> findByOriginalUrl(String originalUrl);
}
