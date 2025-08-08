package com.example.mymechanic.client;

import javax.websocket.CloseReason;
import javax.websocket.Session;

public interface MechanicClient {
    void connect(String token,String username);

    void onOpen(Session session);

    void onMessage(String message);

    void onClose(Session session, CloseReason reason);

    void sendMessage(String message);
}
