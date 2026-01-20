package com.example.rate_limiter.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class RateLimiterService {

    private static final int MAX_REQUESTS = 5;   
    private static final int WINDOW_SECONDS = 60;

    @Autowired
    private RedisTemplate<String, Integer> redisTemplate;

    public boolean isAllowed(String clientId) {

        String key = "rate_limit:" + clientId;

        Long requestCount = redisTemplate.opsForValue().increment(key);

        if (requestCount == 1) {
            redisTemplate.expire(key, WINDOW_SECONDS, TimeUnit.SECONDS);
        }

        return requestCount <= MAX_REQUESTS;
    }
}