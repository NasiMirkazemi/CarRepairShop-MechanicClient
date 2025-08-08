package com.example.mymechanic.context;

import com.example.mymechanic.dto.LoginResponse;


public class MechanicRequestContext {

    private static final ThreadLocal<LoginResponse> CONTEXT = new ThreadLocal<>();

    public static void set(LoginResponse loginResponse) {
        CONTEXT.set(loginResponse);
    }

    public static LoginResponse get() {
        return CONTEXT.get();
    }

    public static void clear() {
        CONTEXT.remove();
    }

}
