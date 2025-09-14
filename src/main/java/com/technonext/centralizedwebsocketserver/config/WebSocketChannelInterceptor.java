package com.technonext.centralizedwebsocketserver.config;

import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.stereotype.Component;

import java.security.Principal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class WebSocketChannelInterceptor implements ChannelInterceptor {

    private final Map<String, String> sessionUserMap = new ConcurrentHashMap<>();

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(message, StompHeaderAccessor.class);

        if (accessor != null) {
            if (StompCommand.CONNECT.equals(accessor.getCommand())) {
                // Get user info from headers
                String userId = accessor.getFirstNativeHeader("userId");
                String sessionId = accessor.getSessionId();

                if (userId != null && sessionId != null) {
                    sessionUserMap.put(sessionId, userId);

                    // CRITICAL: Create a user Principal for Spring's user destination resolution
                    accessor.setUser(() -> userId);

                    System.out.println("✅ User connected: " + userId + " with session: " + sessionId);
                    System.out.println("👥 Active users: " + sessionUserMap.values());
                }
            } else if (StompCommand.DISCONNECT.equals(accessor.getCommand())) {
                String sessionId = accessor.getSessionId();
                String userId = sessionUserMap.remove(sessionId);
                System.out.println("❌ User disconnected: " + userId + " with session: " + sessionId);
            }
        }

        return message;
    }

    public Map<String, String> getSessionUserMap() {
        return new ConcurrentHashMap<>(sessionUserMap);
    }
}