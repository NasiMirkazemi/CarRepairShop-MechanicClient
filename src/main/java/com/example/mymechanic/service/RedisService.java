package com.example.mymechanic.service;

public interface RedisService {
    String storeToken(Integer userId, String token);
    String getCurrentToken(Integer userId);
    void deleteToken(Integer userId);
}
