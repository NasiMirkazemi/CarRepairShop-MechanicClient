package com.example.mymechanic.config;

import com.example.mymechanic.interceptor.JwtInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Configuration
@Component
@RequiredArgsConstructor
public class MyConfig {
    private final JwtInterceptor jwtInterceptor;

    @Bean
    @Qualifier("unauthenticatedRestTemplate")
    public RestTemplate unauthenticatedRestTemplate() {
        return new RestTemplate();
    }

    @Bean
    @Qualifier("authenticatedRestTemplate")
    public RestTemplate authenticatedRestTemplate(JwtInterceptor jwtInterceptor) {
        RestTemplate restTemplate = new RestTemplate();
        restTemplate.getInterceptors().add(jwtInterceptor);
        return restTemplate;
    }

}
