package com.technonext.centralizedwebsocketserver.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import java.util.Map;

@Controller
public class WebSocketController {

    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketController(SimpMessagingTemplate messagingTemplate) {
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/send-to-user")
    public void sendToSpecificUser(@Payload Map<String, Object> message) {
        String targetUser = (String) message.get("targetUser");
        String content = (String) message.get("content");

        messagingTemplate.convertAndSendToUser(targetUser, "/queue/notifications", content);
    }

    @MessageMapping("/broadcast")
    public void broadcastMessage(@Payload String message) {
        messagingTemplate.convertAndSend("/topic/general", message);
    }
}