package com.urlshortner.urlshortener.service;

import com.urlshortner.urlshortener.entity.Url;
import com.urlshortner.urlshortener.repository.UrlRepository;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class UrlService {

    private final UrlRepository urlRepository;

    public UrlService(UrlRepository urlRepository) {
        this.urlRepository = urlRepository;
    }

    // Generate random 6-character short code
    private String generateShortCode() {
        String characters = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        StringBuilder code = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < 6; i++) {
            code.append(characters.charAt(random.nextInt(characters.length())));
        }

        return code.toString();
    }

    // Create short URL
    public String shortenUrl(String originalUrl) {

        if (originalUrl == null || originalUrl.isBlank()) {
            throw new IllegalArgumentException("URL cannot be empty");
        }

        originalUrl = originalUrl.trim(); // 🔥 removes hidden spaces/newlines

        // Ensure URL starts with http or https
        if (!originalUrl.startsWith("http://") && !originalUrl.startsWith("https://")) {
            originalUrl = "https://" + originalUrl;
        }

        String shortCode = generateShortCode();

        Url url = new Url(originalUrl, shortCode);
        urlRepository.save(url);

        return shortCode;
    }

    // Get original URL from short code
    public String getOriginalUrl(String shortCode) {

        return urlRepository.findByShortCode(shortCode)
                .map(Url::getOriginalUrl)
                .map(String::trim)
                .orElse(null);
    }
}
