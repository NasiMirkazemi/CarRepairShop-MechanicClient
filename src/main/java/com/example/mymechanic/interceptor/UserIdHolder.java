package com.example.mymechanic.interceptor;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
public class UserIdHolder {
    private Integer userId;

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public boolean hasUseId() {
        return userId != null;
    }

    public void clear() {
        userId = null;
    }
}
