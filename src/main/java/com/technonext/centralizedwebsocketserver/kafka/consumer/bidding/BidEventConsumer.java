package com.technonext.centralizedwebsocketserver.kafka.consumer.bidding;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.event.bidding.BidNotificationEvent;
import com.technonext.centralizedwebsocketserver.service.rabbitmq.RabbitQueueManager;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BidEventConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;
    private final RabbitQueueManager rabbitQueueManager;  // NEW

    @KafkaListener(topics = KafkaTopics.Bidding.WEBSOCKET_BID_EVENTS)
    public void handleBidEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("received {}", eventJson);
        BidNotificationEvent event = objectMapper.readValue(eventJson, BidNotificationEvent.class);
        log.info("Received bid event: {} for recipient: {}", event.getEventType(), event.getRecipient());

        // Send notification to user
        webSocketService.sendToUser(event.getRecipient(), "/queue/bid", event);

        // Purge queues on session end events (for drivers)
        if (shouldPurgeQueue(event.getEventType())) {
            log.info("Purging queues for driver: {} due to event: {}", event.getRecipient(), event.getEventType());
            rabbitQueueManager.purgeUserQueue(event.getRecipient(), "bid");
            rabbitQueueManager.purgeUserQueue(event.getRecipient(), "session");
        }
    }

    private boolean shouldPurgeQueue(String eventType) {
        return "SESSION_CANCELLED".equals(eventType)
                || "SESSION_COMPLETED_OTHER_SELECTED".equals(eventType)
                || "SESSION_WON".equals(eventType)
                || "SESSION_EXPIRED".equals(eventType);
    }
}