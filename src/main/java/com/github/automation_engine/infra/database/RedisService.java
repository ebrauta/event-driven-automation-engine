package com.github.automation_engine.infra.database;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
public class RedisService {
    private final RedisTemplate<String, String> redisTemplate;

    public RedisService(RedisTemplate<String, String> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public boolean isProcessed(String key){
        return redisTemplate.hasKey(key);
    }

    public void markProcessed(String key, Duration ttl){
        redisTemplate.opsForValue().set(key, "1", ttl);
    }
}
