package com.urlshortner.urlshortener.controller;

import com.urlshortner.urlshortener.service.UrlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api")   // ✅ IMPORTANT: Add base path
public class UrlController {

    private final UrlService urlService;

    public UrlController(UrlService urlService) {
        this.urlService = urlService;
    }

    // 🔹 Create Short URL
    @PostMapping("/shorten")
    public ResponseEntity<String> shorten(@RequestBody String originalUrl) {

        String shortCode = urlService.shortenUrl(originalUrl);

        return ResponseEntity.ok("http://localhost:8081/" + shortCode);
    }

    // 🔹 Redirect to Original URL
    @GetMapping("/{shortCode:[a-zA-Z0-9]+}")   // ✅ Regex restriction
    public ResponseEntity<Void> redirect(@PathVariable String shortCode) {

        String originalUrl = urlService.getOriginalUrl(shortCode);

        if (originalUrl == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity
                .status(302)
                .location(URI.create(originalUrl))
                .build();
    }
}
