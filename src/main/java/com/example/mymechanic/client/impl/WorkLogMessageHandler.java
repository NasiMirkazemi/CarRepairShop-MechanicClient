package com.example.mymechanic.client.impl;

import com.example.mymechanic.dto.websocket.WorkLogNotificationMessage;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

public class WorkLogMessageHandler implements StompFrameHandler {
    @Override
    public Type getPayloadType(StompHeaders headers) {
        return WorkLogNotificationMessage.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        try {
            if (payload == null) {

                System.out.println("Payload is null");
                return;
            }
            if (payload instanceof WorkLogNotificationMessage) {
                WorkLogNotificationMessage message = (WorkLogNotificationMessage) payload;
                System.out.println("Received WorkLog Message" + message);

            }
        } catch (Exception e) {
            System.out.println("Error handling message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
