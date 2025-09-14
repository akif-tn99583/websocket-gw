package com.technonext.centralizedwebsocketserver.service;

import com.technonext.centralizedwebsocketserver.config.WebSocketChannelInterceptor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class WebSocketMessageService {

    private final SimpMessagingTemplate messagingTemplate;
    private final WebSocketChannelInterceptor interceptor;

    public WebSocketMessageService(SimpMessagingTemplate messagingTemplate,
                                   WebSocketChannelInterceptor interceptor) {
        this.messagingTemplate = messagingTemplate;
        this.interceptor = interceptor;
    }

    public void sendNotificationToUser(String userId, Object message) {
        messagingTemplate.convertAndSendToUser(userId, "/queue/notifications", message);
    }

    public void broadcastToAll(Object message) {
        messagingTemplate.convertAndSend("/topic/general", message);
    }

    public Set<String> getActiveUsers() {
        return new HashSet<>(interceptor.getSessionUserMap().values());
    }
}