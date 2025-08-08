package com.example.mymechanic.service;

import com.example.mymechanic.dto.websocket.BroadcastMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public interface PrivateMessageProcessor {
    Logger log = LoggerFactory.getLogger(PrivateMessageProcessor.class);
    public void processPrivateMessage(BroadcastMessage message);
}
