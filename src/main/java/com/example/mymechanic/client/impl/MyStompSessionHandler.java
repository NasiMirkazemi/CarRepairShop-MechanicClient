package com.example.mymechanic.client.impl;

import com.example.mymechanic.dto.websocket.BroadcastMessage;
import com.example.mymechanic.service.AssignmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.lang.Nullable;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.messaging.simp.stomp.StompSessionHandlerAdapter;

import java.lang.reflect.Type;

@RequiredArgsConstructor
public class MyStompSessionHandler extends StompSessionHandlerAdapter {
    private final AssignmentService assignmentService;
    private final WebSocketSender webSocketSender;
    private final String username;

    // all methods implemented with empty bodies
    @Override
    public Type getPayloadType(StompHeaders headers) {
        return BroadcastMessage.class;
    }

    @Override
    public void handleFrame(StompHeaders headers, @Nullable Object payload) {
        BroadcastMessage broadcastMessage = (BroadcastMessage) payload;
        System.out.println("Received: " + broadcastMessage.getMessage());
    }

    @Override
    public void afterConnected(StompSession session, StompHeaders connectedHeaders) {
        System.out.println("Mechanic App Connected!");
        webSocketSender.setSession(session);

        BroadcastMessage hiMessage = new BroadcastMessage("Hello from Mechanic App!!");
        session.send("/app/send-message", hiMessage);
        session.subscribe("/topic/messages", new MyStompFrameHandler());
        session.subscribe("/user/queue/private", new MyPrivateMessageHandler());
        session.setAutoReceipt(true);
        String assignmentDestination = "/user/" + username + "/queue/assignments";
        StompSession.Subscription assignmentSubscription = session.subscribe(assignmentDestination,
                new AssignmentMessageHandler(assignmentService));
        System.out.println("Subscribed to /user/queue/assignments. Subscription: " + assignmentSubscription);
        String workLogDestination = "/user/" + username + "/queue/workLog";
        StompSession.Subscription workLogSubscription = session.subscribe(workLogDestination
                , new WorkLogMessageHandler());

    }


    @Override
    public void handleException(StompSession session, @Nullable StompCommand command, StompHeaders headers, byte[] payload, Throwable exception) {
        exception.printStackTrace();
    }

    @Override
    public void handleTransportError(StompSession session, Throwable exception) {
        System.err.println("Transport error: " + exception.getMessage());
    }


}
