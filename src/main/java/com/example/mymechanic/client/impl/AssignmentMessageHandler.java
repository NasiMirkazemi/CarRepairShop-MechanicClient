package com.example.mymechanic.client.impl;

import com.example.mymechanic.dto.websocket.AssignmentMessage;
import com.example.mymechanic.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompFrameHandler;
import org.springframework.messaging.simp.stomp.StompHeaders;

import java.lang.reflect.Type;

@Slf4j
@RequiredArgsConstructor
public class AssignmentMessageHandler implements StompFrameHandler {
    private final AssignmentService assignmentService;

    @Override
    public Type getPayloadType(StompHeaders headers) {
        System.out.println("🧩 getPayloadType called for assignment!");
        return AssignmentMessage.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, Object payload) {
        try {
            if (payload == null) {
                System.out.println("⚠️ Payload is null!");
                return;
            }
            if (payload instanceof AssignmentMessage) {
                AssignmentMessage message = (AssignmentMessage) payload;

                System.out.println("📥 handleFrame called!");

                System.out.println("📥 Payload: " + payload);
                assignmentService.notifyNewAssignment(message);
                assignmentService.promptMechanic(message);
                assignmentService.acceptAssignment(message);

            }
        } catch (Exception e) {
            System.out.println("Error handling message: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
