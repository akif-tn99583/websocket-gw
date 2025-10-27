package com.technonext.centralizedwebsocketserver.kafka.consumer.bidding;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.event.bidding.BidNotificationEvent;
import com.technonext.centralizedwebsocketserver.service.WebSocketService;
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

    @KafkaListener(topics = KafkaTopics.Bidding.WEBSOCKET_BID_EVENTS)
    public void handleBidEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("received {}", eventJson);
        BidNotificationEvent event = objectMapper.readValue(eventJson, BidNotificationEvent.class);
        log.info("Received bid event object: {}", event);
        log.info("Received bid event: {} for recipient: {}", event.getEventType(), event.getRecipient());
        webSocketService.sendToUser(event.getRecipient(), "/queue/bid", event);
    }
}
