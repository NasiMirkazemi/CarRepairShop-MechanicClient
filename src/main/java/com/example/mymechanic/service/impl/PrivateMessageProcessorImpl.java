package com.example.mymechanic.service.impl;

import com.example.mymechanic.dto.websocket.BroadcastMessage;
import com.example.mymechanic.service.PrivateMessageProcessor;

public class PrivateMessageProcessorImpl implements PrivateMessageProcessor {
    @Override
    public void processPrivateMessage(BroadcastMessage message) {
        System.out.println(message);
    }
}
