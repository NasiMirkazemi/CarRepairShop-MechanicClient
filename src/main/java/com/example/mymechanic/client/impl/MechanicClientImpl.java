package com.example.mymechanic.client.impl;

import com.example.mymechanic.client.MechanicClient;
import com.example.mymechanic.service.AssignmentService;
import com.example.mymechanic.service.impl.JwtUtils;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.stomp.StompHeaders;
import org.springframework.messaging.simp.stomp.StompSession;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHttpHeaders;
import org.springframework.web.socket.messaging.WebSocketStompClient;

import javax.websocket.CloseReason;
import javax.websocket.Session;
import java.util.concurrent.CompletableFuture;

@RequiredArgsConstructor
@Component
public class MechanicClientImpl implements MechanicClient {
// So now you understand: this class is used after login, to make a WebSocket connection with JWT token.

    private final Logger logger = LoggerFactory.getLogger(MechanicClientImpl.class);
    private final WebSocketStompClient stompClient;
    private final AssignmentService assignmentService;
    private final WebSocketSender webSocketSender;
    private final JwtUtils jwtUtils;
    private StompSession stompSession;
    private String uri = "ws://localhost:8081/api/ws/core/mechanic";

    @Override
    public void connect(String jwtToken,String username) {
        logger.info("🔌 Attempting WebSocket connection to Core App...");


        // 1. Prepare HTTP headers for WebSocket handshake
        WebSocketHttpHeaders handshakeHeaders = new WebSocketHttpHeaders();
        handshakeHeaders.add("Authorization", "Bearer " + jwtToken);
        //Without the space, it sends "Bearerabc.def.xyz" instead of "Bearer abc.def.xyz", which causes the server to reject it.
        logger.debug("📝 WebSocket handshake headers prepared.");

        // 2. Prepare STOMP headers (used after handshake)
        //➡️ This sends the token inside the STOMP CONNECT frame, which is what Spring Security usually reads.
        StompHeaders connectHeaders = new StompHeaders();
        connectHeaders.add("Authorization", "Bearer " + jwtToken);
        logger.debug("📝 STOMP connect headers prepared.");

        // 3. Make the WebSocket connection using STOMP
        //➡️ This line does the real work:
        //•It does not block, it runs in the background.
        //•It returns a CompletableFuture<StompSession> — a promise that you will get a StompSession when the connection is ready.
        CompletableFuture<StompSession> future = stompClient.connectAsync(uri,   //	•	Connect to the WebSocket server (Core App)
                handshakeHeaders,                                                //	•	Send the headers (with JWT)
                connectHeaders,                                                  //	•	Use the session handler (MyStompSessionHandler)
                new MyStompSessionHandler(assignmentService, webSocketSender,username));
        future.thenAccept(session -> {
            this.stompSession = session;
            logger.info("✅ WebSocket connected! Session ID: " + session.getSessionId());
        }).exceptionally(ex -> {
            logger.info("❌ Failed to connect WebSocket", ex);
            return null;
        });
    }

    @Override
    public void onOpen(Session session) {

    }

    @Override
    public void onMessage(String message) {

    }

    @Override
    public void onClose(Session session, CloseReason reason) {

    }

    @Override
    public void sendMessage(String message) {

    }

    public void sendMessage(String destination, String message) {

    }


}
