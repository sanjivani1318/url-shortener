package com.urlshortner.urlshortener.controller;

import com.urlshortner.urlshortener.service.UrlService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class WebController {

    private final UrlService urlService;

    public WebController(UrlService urlService) {
        this.urlService = urlService;
    }

    @GetMapping("/")
    public String home() {
        return "index";   // loads index.html from templates
    }

    @PostMapping("/shorten-form")
    public String shorten(@RequestParam String originalUrl, Model model) {
        String shortCode = urlService.shortenUrl(originalUrl);
        model.addAttribute("shortUrl", "http://localhost:8081/" + shortCode);
        return "result";
    }
}
