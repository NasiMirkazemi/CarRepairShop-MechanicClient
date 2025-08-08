package com.example.mymechanic.service.impl;

import com.example.mymechanic.client.MechanicClient;
import com.example.mymechanic.context.MechanicRequestContext;
import com.example.mymechanic.controller.LogoutRequest;
import com.example.mymechanic.dto.MechanicRegister;
import com.example.mymechanic.dto.TokenRefreshRequest;
import com.example.mymechanic.interceptor.UserIdHolder;
import com.example.mymechanic.service.CoreCallerService;
import com.example.mymechanic.dto.LoginRequest;
import com.example.mymechanic.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@RequiredArgsConstructor
@Service
public class CoreCallerServiceImpl implements CoreCallerService {

    @Qualifier("unauthenticatedRestTemplate")
    private final RestTemplate unauthenticatedRestTemplate;
    private final RedisServiceImpl tokenService;
    private final MechanicClient mechanicClient;
    private final UserIdHolder userIdHolder;
    @Value("${core.auth.login.url}")
    private String loginUrl;
    @Value("${core.auth.register.url}")
    private String registerUrl;
    @Value("${core.auth.refreshToken.url}")
    private String refreshTokenUrl;
    @Value("${core.auth.logout.url}")
    private String logoutUrl;

    public LoginResponse login(LoginRequest loginRequest) {
        System.out.println("LOGIN REQUEST: " + loginRequest);
        System.out.println("USERNAME: " + loginRequest.getUsername());
        System.out.println("PASSWORD: " + loginRequest.getPassword());
        //This tells the Core App to expect JSON input.
        // Set headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        // Wrap the request and headers in HttpEntity
        HttpEntity<LoginRequest> entity = new HttpEntity<>(loginRequest, headers);
        ResponseEntity<LoginResponse> response = unauthenticatedRestTemplate.exchange(
                loginUrl,
                HttpMethod.POST,
                entity,
                LoginResponse.class);

        LoginResponse loginResponse = response.getBody();
        if (loginResponse == null) {
            throw new IllegalStateException("Login failed: no body returned");
        }


        tokenService.storeToken(loginResponse.getUserId(), loginResponse.getAccessToken());
        tokenService.storeRefreshToken(loginResponse.getUserId(), loginResponse.getRefreshToken());
        mechanicClient.connect(loginResponse.getAccessToken(), loginResponse.getUsername());
        MechanicRequestContext.set(loginResponse);
        userIdHolder.setUserId(loginResponse.getUserId());

        return loginResponse;
    }

    public String logout() {
        Integer userId = userIdHolder.getUserId();
        if (userId == null) throw new IllegalStateException("No User found ");
        String token = tokenService.getRefreshToken(userId);
        if (token == null) throw new IllegalStateException("No refresh token found for user: " + userId);
        LogoutRequest logoutRequest = new LogoutRequest(token);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<LogoutRequest> entity = new HttpEntity<>(logoutRequest, headers);
        ResponseEntity<String> logoutMessage =unauthenticatedRestTemplate.exchange(
                logoutUrl,
                HttpMethod.POST,
                entity,
                String.class);
        return logoutMessage.getBody();

    }

    public LoginResponse refreshToken() {
        Integer userId = userIdHolder.getUserId();
        String refreshToken = tokenService.getRefreshToken(userId);
        if (refreshToken == null) {
            throw new IllegalStateException("No refresh token found for user: " + userId);
        }
        TokenRefreshRequest request = new TokenRefreshRequest(refreshToken);
        System.out.println(refreshToken);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<TokenRefreshRequest> entity = new HttpEntity<>(request, headers);
        ResponseEntity<LoginResponse> response = unauthenticatedRestTemplate.exchange(
                refreshTokenUrl,
                HttpMethod.POST,
                entity,
                LoginResponse.class
        );
        LoginResponse loginResponse = response.getBody();
        if (loginResponse == null) {
            throw new IllegalStateException("Refresh failed: no body returned");
        }
        tokenService.storeToken(loginResponse.getUserId(), loginResponse.getAccessToken());
        mechanicClient.connect(loginResponse.getAccessToken(), loginResponse.getUsername());
        MechanicRequestContext.set(loginResponse);
        userIdHolder.setUserId(loginResponse.getUserId());
        return loginResponse;

    }

    public MechanicRegister register(MechanicRegister mechanicDto) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<MechanicRegister> entity = new HttpEntity<>(mechanicDto, headers);
        ResponseEntity<MechanicRegister> response = unauthenticatedRestTemplate.postForEntity(registerUrl, entity, MechanicRegister.class);
        return response.getBody();
    }

}
