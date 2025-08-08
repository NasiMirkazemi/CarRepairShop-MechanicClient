package com.example.mymechanic.client.impl;

import com.example.mymechanic.dto.websocket.BroadcastMessage;
import com.example.mymechanic.service.PrivateMessageProcessor;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

@RequiredArgsConstructor
public class MyPrivateMessageHandler implements StompFrameHandler {
    private PrivateMessageProcessor privateMessageProcessor;

    @Override
    public Type getPayloadType(StompHeaders headers) {
        return BroadcastMessage.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        BroadcastMessage message = (BroadcastMessage) payload;
        System.out.println("Received private message: " + message);
        privateMessageProcessor.processPrivateMessage(message);

    }
}
