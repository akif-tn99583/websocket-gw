package com.technonext.centralizedwebsocketserver.controller;


import com.technonext.centralizedwebsocketserver.model.dto.request.ping.PingTestRequest;
import com.technonext.centralizedwebsocketserver.model.dto.response.ping.PingTestResponse;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class TestMessageController {

    private final WebSocketService webSocketService;

    /**
     * Simple ping-pong test endpoint
     * Client sends to: /app/test/ping
     * Client receives at: /user/queue/test
     */
    @MessageMapping("/test/ping")
    public void handlePingTest(@Payload PingTestRequest request) {
        try {
            log.info("Received ping test from user: {} with message: {}",
                    request.getUsername(), request.getMessage());

            // Basic validation
            if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
                log.warn("Missing username in ping test request");
                return;
            }

            // Create response
            PingTestResponse response = PingTestResponse.builder()
                    .username(request.getUsername())
                    .message(request.getMessage())
                    .serverTimestamp(System.currentTimeMillis())
                    .status("success")
                    .build();

            // Send back to the same user
            webSocketService.sendToUser(request.getUsername(), "/queue/test", response);

            log.debug("Successfully echoed ping test to user: {}", request.getUsername());

        } catch (Exception e) {
            log.error("Failed to handle ping test", e);
        }
    }
}