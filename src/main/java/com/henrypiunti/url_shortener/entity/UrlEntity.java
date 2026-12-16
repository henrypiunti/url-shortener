package com.henrypiunti.url_shortener.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "urls")
@Builder
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class UrlEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 2048, unique = true)
    private String originalUrl;
}
