package com.example.mymechanic.client.impl;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.extern.log4j.Log4j;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.stereotype.Component;

@Component
@Slf4j

public class WebSocketSender {
    private StompSession session;

    public void setSession(StompSession session) {
        if (this.session == null) {
            this.session = session;// only set once
        }
    }


    public void send(String destination, Object payload) {
        try {
            session.send(destination, payload);
        } catch (Exception e) {
            log.error("Failed to send message to destination: {}. Error: {}", destination, e.getMessage());
        }
    }
}
