package com.example.mymechanic.service.impl;

import com.example.mymechanic.service.RedisService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;


@Service
@RequiredArgsConstructor
public class RedisServiceImpl implements RedisService {
    private final RedisTemplate<String, Object> redisTemplate;

    public String storeToken(Integer userId, String token) {
        if (userId == null)
            throw new IllegalArgumentException("User id can not be null");
        redisTemplate.opsForValue().set(userId.toString(), token, Duration.ofHours(2));  // Storing token directly in Redis
        return token;
    }


    public String getCurrentToken(Integer userId) {
        if (userId == null)
            throw new IllegalArgumentException("User id cannot be null");
        return (String) redisTemplate.opsForValue().get(userId.toString());
    }

    public String storeRefreshToken(Integer userId, String refreshToken) {
        if (userId == null)
            throw new IllegalArgumentException("User id cannot be null");
        String key = "refreshToken:" + userId.toString();
        redisTemplate.opsForValue().set(key, refreshToken, Duration.ofDays(7));
        return refreshToken;
    }

    public String getRefreshToken(Integer userId) {
        if (userId == null) throw new IllegalArgumentException("User id cannot be null");
        String key = "refreshToken:" + userId.toString();
        return (String) redisTemplate.opsForValue().get(key);
    }

    public void deleteToken(Integer userId) {
        if (userId == null)
            throw new IllegalArgumentException("User id cannot be null");
        redisTemplate.delete(userId.toString());
        redisTemplate.delete("refreshToken:" + userId.toString());


    }

}
