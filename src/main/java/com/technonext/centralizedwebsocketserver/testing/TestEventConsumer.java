package com.technonext.centralizedwebsocketserver.testing;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.service.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TestEventConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;

    @KafkaListener(
            topics = "test.websocket.events",
            groupId = "websocket-gateway-test-group"
    )
    public void handleTestEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("Test event received: {}", eventJson);

        TestMessage message = objectMapper.readValue(eventJson, TestMessage.class);

        // Send to WebSocket
        webSocketService.sendToUser(
                message.getRecipient(),
                "/queue/test",  // simple test queue
                message
        );

        log.info("Test message sent to user: {}", message.getRecipient());
    }
}
