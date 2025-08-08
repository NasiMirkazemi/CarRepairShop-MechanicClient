package com.example.mymechanic.dto.websocket;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BroadcastMessage implements Serializable {
    private String message;

    @Override
    public String toString() {
        return "BroadcastMessage{" +
                "message='" + message + '\'' +
                '}';
    }
}
