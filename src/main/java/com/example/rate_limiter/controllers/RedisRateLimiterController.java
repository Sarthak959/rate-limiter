package com.example.rate_limiter.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class RedisRateLimiterController {

    @GetMapping("/test")
    public String test() {
        return "API call successful";
    }
}