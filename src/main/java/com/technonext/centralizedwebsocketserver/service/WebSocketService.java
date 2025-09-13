package com.technonext.centralizedwebsocketserver.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.PropertyNamingStrategies;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WebSocketService {

    private final SimpMessagingTemplate messagingTemplate;
    private final ObjectMapper objectMapper;

//    public void sendToUser(String username, String destination, Object payload) {
//        try {
//            // Convert to snake_case JSON and back to ensure proper formatting
//            Object snakeCasePayload = convertToSnakeCase(payload);
//            messagingTemplate.convertAndSendToUser(username, destination, snakeCasePayload);
//            log.debug("Sent message to user {} at destination {}", username, destination);
//        } catch (Exception e) {
//            log.error("Failed to send message to user {} at destination {}", username, destination, e);
//        }
//    }

    public void sendToUser(String username, String destination, Object payload) {
        try {
            // Create durable queue name: user.{username}.{destination}
            String durableQueue = "/queue/user." + username + destination.replace("/queue/", ".");

            Object snakeCasePayload = convertToSnakeCase(payload);
            messagingTemplate.convertAndSend(durableQueue, snakeCasePayload);
            log.debug("Sent message to durable queue {} for user {}", durableQueue, username);
        } catch (Exception e) {
            log.error("Failed to send message to durable queue for user {}", username, e);
        }
    }

    public void sendToTopic(String destination, Object payload) {
        try {
            Object snakeCasePayload = convertToSnakeCase(payload);
            messagingTemplate.convertAndSend(destination, snakeCasePayload);
            log.debug("Sent message to topic {}", destination);
        } catch (Exception e) {
            log.error("Failed to send message to topic {}", destination, e);
        }
    }

    private Object convertToSnakeCase(Object payload) throws Exception {
        // Create a temporary ObjectMapper with snake_case naming strategy
        ObjectMapper snakeCaseMapper = objectMapper.copy()
                .setPropertyNamingStrategy(PropertyNamingStrategies.SNAKE_CASE);

        // Convert to JSON string with snake_case, then back to Object
        String jsonString = snakeCaseMapper.writeValueAsString(payload);
        return snakeCaseMapper.readValue(jsonString, Object.class);
    }
}