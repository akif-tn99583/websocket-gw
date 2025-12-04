package com.technonext.centralizedwebsocketserver.kafka.consumer.bidding;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.event.bidding.SessionNotificationEvent;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class SessionEventConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = KafkaTopics.Bidding.WEBSOCKET_SESSION_EVENTS)
    public void handleSessionEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("received {}", eventJson);
        SessionNotificationEvent event = objectMapper.readValue(eventJson, SessionNotificationEvent.class);
        log.info("Received session event: {} for recipient: {}", event.getEventType(), event.getRecipient());
        webSocketService.sendToUser(event.getRecipient(), "/queue/session", event);
    }
}
