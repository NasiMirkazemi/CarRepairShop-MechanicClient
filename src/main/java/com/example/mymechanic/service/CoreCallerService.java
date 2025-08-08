package com.example.mymechanic.service;

import com.example.mymechanic.dto.LoginRequest;
import com.example.mymechanic.dto.LoginResponse;
import com.example.mymechanic.dto.MechanicRegister;

public interface CoreCallerService {
    LoginResponse login(LoginRequest loginRequest);

    MechanicRegister register(MechanicRegister registerMechanicDto);

    LoginResponse refreshToken();
}
