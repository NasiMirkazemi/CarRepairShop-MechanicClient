package com.example.mymechanic.controller;

import com.example.mymechanic.context.MechanicRequestContext;
import com.example.mymechanic.dto.LoginRequest;
import com.example.mymechanic.dto.LoginResponse;
import com.example.mymechanic.dto.MechanicLoginResult;
import com.example.mymechanic.dto.MechanicRegister;
import com.example.mymechanic.service.impl.CoreCallerServiceImpl;
import com.example.mymechanic.service.impl.RedisServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/coreController")
@RequiredArgsConstructor
public class CoreCallerController {
    private final RedisServiceImpl redisService;
    private final CoreCallerServiceImpl coreCallerService;


    @PostMapping("/register")
    public ResponseEntity<MechanicRegister> register(@RequestBody @Valid MechanicRegister mechanicDto) {
        MechanicRegister registerMechanicDto = coreCallerService.register(mechanicDto);
        registerMechanicDto.getUser().setPassword(null);
        return ResponseEntity.ok(registerMechanicDto);
    }


    @PostMapping("/login")
    public ResponseEntity<MechanicLoginResult> login(@RequestBody @Valid LoginRequest loginRequest) {
        LoginResponse loginResponse = coreCallerService.login(loginRequest);

        MechanicLoginResult result = MechanicLoginResult.builder()
                .userId(loginResponse.getUserId())
                .build();

        return ResponseEntity.ok(result);
    }

    @PostMapping("/logout")
    public ResponseEntity<String> logout() {
        String logoutMessage = coreCallerService.logout();
        return ResponseEntity.ok(logoutMessage);
    }
}
