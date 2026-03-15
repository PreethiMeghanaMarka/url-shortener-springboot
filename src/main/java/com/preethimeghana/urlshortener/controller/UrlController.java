package com.preethimeghana.urlshortener.controller;

import com.preethimeghana.urlshortener.model.UrlMapping;
import com.preethimeghana.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    @PostMapping("/shorten")
    public ResponseEntity<String> shortenUrl(@RequestBody String originalUrl) {

        UrlMapping mapping = urlService.createShortUrl(originalUrl);

        String shortUrl = "http://localhost:8081/" + mapping.getShortCode();

        return ResponseEntity.ok(shortUrl);
    }

    @GetMapping("/{shortCode}")
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {

        Optional<UrlMapping> mapping = urlService.incrementClickCount(shortCode);

        if (mapping.isPresent()) {
            return ResponseEntity
                    .status(302)
                    .location(URI.create(mapping.get().getOriginalUrl()))
                    .build();
        }

        return ResponseEntity.notFound().build();
    }
}