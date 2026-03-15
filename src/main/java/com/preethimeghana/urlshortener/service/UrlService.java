package com.preethimeghana.urlshortener.service;

import com.preethimeghana.urlshortener.model.UrlMapping;
import com.preethimeghana.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.Random;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    private static final String CHARACTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int SHORT_CODE_LENGTH = 6;
    private final Random random = new Random();

    public String generateShortCode() {
        StringBuilder code = new StringBuilder();

        for (int i = 0; i < SHORT_CODE_LENGTH; i++) {
            int index = random.nextInt(CHARACTERS.length());
            code.append(CHARACTERS.charAt(index));
        }

        return code.toString();
    }

    public UrlMapping createShortUrl(String originalUrl) {

        String shortCode = generateShortCode();

        UrlMapping mapping = new UrlMapping(shortCode, originalUrl);

        return urlRepository.save(mapping);
    }

    public Optional<UrlMapping> getOriginalUrl(String shortCode) {
        return urlRepository.findByShortCode(shortCode);
    }

    public Optional<UrlMapping> incrementClickCount(String shortCode) {

        Optional<UrlMapping> mapping = urlRepository.findByShortCode(shortCode);

        if (mapping.isPresent()) {
            UrlMapping url = mapping.get();
            url.setClickCount(url.getClickCount() + 1);
            urlRepository.save(url);
        }

        return mapping;
    }
}