package com.example.mymechanic.client.impl;

import com.example.mymechanic.dto.websocket.BroadcastMessage;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

public class MyStompFrameHandler implements StompFrameHandler {
    @Override
    public Type getPayloadType(StompHeaders headers) {
        return BroadcastMessage.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        BroadcastMessage broadcastMessage = (BroadcastMessage) payload;
        System.out.println("Mechanic App received broadcast: " + broadcastMessage.getMessage());

    }
}
