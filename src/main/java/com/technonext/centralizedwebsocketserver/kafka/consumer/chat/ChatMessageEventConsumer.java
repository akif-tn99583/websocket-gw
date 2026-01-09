package com.technonext.centralizedwebsocketserver.kafka.consumer.chat;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.event.chat.MessageReceiveEvent;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatMessageEventConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = KafkaTopics.Chat.CHAT_MESSAGE_EVENT)
    public void handleChatMessageEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("Received chat message event: {}", eventJson);

        MessageReceiveEvent event = objectMapper.readValue(eventJson, MessageReceiveEvent.class);

        log.info("Received chat message for trip: {} from sender: {} to receiver: {}",
                event.getTripId(), event.getSenderId(), event.getReceiverId());

        // Send to the receiver via WebSocket
        webSocketService.sendToTopic("/topic/trip." + event.getTripId() + ".chat", event);
    }
}