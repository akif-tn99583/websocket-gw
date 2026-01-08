package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.kafka.producer.chat.ChatPublisherService;
import com.technonext.centralizedwebsocketserver.model.dto.request.chat.SendChatMessageRequest;
import com.technonext.centralizedwebsocketserver.model.kafka.command.chat.MessageSentCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class ChatMessageController {

    private final ChatPublisherService chatPublisherService;

    /**
     * Handle chat messages from WebSocket clients
     * Client sends to: /app/chat/send
     */
    @MessageMapping("/chat/send")
    public void handleChatMessage(@Payload SendChatMessageRequest request) {

        try {
            log.info("Received chat message for trip: {} from sender: {} to receiver: {}",
                    request.getTripId(), request.getSenderId(), request.getReceiverId());

            // Minimal validation - just check required fields
            if (request.getTripId() == null || request.getTripId().trim().isEmpty()) {
                log.warn("Missing tripId in chat message");
                return;
            }

            if (request.getSenderId() == null || request.getSenderId().trim().isEmpty()) {
                log.warn("Missing senderId in chat message");
                return;
            }

            if (request.getReceiverId() == null || request.getReceiverId().trim().isEmpty()) {
                log.warn("Missing receiverId in chat message");
                return;
            }

            // Map to Kafka command
            MessageSentCommand command = MessageSentCommand.builder()
                    .tripId(request.getTripId())
                    .senderId(request.getSenderId())
                    .receiverId(request.getReceiverId())
                    .messageType(request.getMessageType())
                    .messageTemplatePid(request.getMessageTemplatePid())
                    .content(request.getContent())
                    .fileName(request.getFileName())
                    .contentType(request.getContentType())
                    .file(request.getFile())
                    .sentAt(request.getSentAt())
                    .deliveredAt(request.getDeliveredAt())
                    .readAt(request.getReadAt())
                    .build();

            // Publish to Kafka - Chat Service will handle validation
            chatPublisherService.publishChatMessage(command);

            log.debug("Successfully published chat message to Kafka for trip: {}", request.getTripId());

        } catch (Exception e) {
            log.error("Failed to handle chat message for trip: {}", request.getTripId(), e);
        }
    }
}