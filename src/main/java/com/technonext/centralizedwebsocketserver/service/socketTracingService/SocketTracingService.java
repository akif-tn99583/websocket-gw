package com.technonext.centralizedwebsocketserver.service.socketTracingService;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity.SocketEvents;
import com.technonext.centralizedwebsocketserver.model.entity.socketDbEntity.SocketSession;
import com.technonext.centralizedwebsocketserver.model.enums.socketTracingEnum.SocketTracingEnum;
import com.technonext.centralizedwebsocketserver.model.repository.socketDbRepository.SocketEventRepository;
import com.technonext.centralizedwebsocketserver.model.repository.socketDbRepository.SocketSessionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class SocketTracingService {

    private final SocketSessionRepository sessionRepo;
    private final SocketEventRepository eventRepo;
    private final ObjectMapper objectMapper;


// Enhanced handleConnect method for SocketTracingService.java
// Replace the existing handleConnect method with this:

    public void handleConnect(String sessionId, StompHeaderAccessor accessor) {
        // Extract userId from authenticated principal (set by WebSocketAuthInterceptor)
        String userId = accessor.getFirstNativeHeader("userId");
        String userType = accessor.getFirstNativeHeader("userType");

        // If principal exists, use it (already authenticated)
        if (accessor.getUser() != null) {
            userId = accessor.getUser().getName(); // This is subjectId from DriverUserDetails
        }

        SocketSession session = new SocketSession();
        session.setSessionId(sessionId);
        session.setUserId(Objects.nonNull(userId) ? userId : "UNAUTHENTICATED"); // Should not happen now
        session.setUserType(userType);
        session.setConnectedAt(Instant.now());
        session.setLastActiveAt(Instant.now());
        session.setIsAlive(true);

        sessionRepo.save(session);

        SocketEvents evt = new SocketEvents();
        evt.setEventId(UUID.randomUUID().toString());
        evt.setSessionId(sessionId);
        evt.setLoggedAt(Instant.now());
        evt.setEventType(SocketTracingEnum.CONNECTED);
        eventRepo.save(evt);

        log.info("Socket session created: sessionId={}, userId={}, userType={}", sessionId, userId, userType);
    }

    public void handleDisconnect(String sessionId) {
        sessionRepo.findById(sessionId).ifPresent(session -> {
            session.setIsAlive(false);
            session.setLastActiveAt(Instant.now());
            sessionRepo.save(session);
        });

        SocketEvents evt = new SocketEvents();
        evt.setEventId(UUID.randomUUID().toString());
        evt.setSessionId(sessionId);
        evt.setLoggedAt(Instant.now());
        evt.setEventType(SocketTracingEnum.DISCONNECTED);
        eventRepo.save(evt);
    }

    public void handleEvent(String sessionId, SocketTracingEnum eventType, StompHeaderAccessor accessor, String payload) {
        SocketEvents evt = new SocketEvents();
        evt.setEventId(UUID.randomUUID().toString());
        evt.setSessionId(sessionId);
        evt.setLoggedAt(Instant.now());
        evt.setEventType(eventType);
        evt.setTopic(accessor.getDestination());
        evt.setPayload(Objects.nonNull(payload) ? payload : null);
        eventRepo.save(evt);

        sessionRepo.findById(sessionId).ifPresent(session -> {
            session.setLastActiveAt(Instant.now());
            sessionRepo.save(session);
        });
    }

    public void logError(StompHeaderAccessor accessor, Exception ex) {
        SocketEvents evt = new SocketEvents();
        evt.setEventId(UUID.randomUUID().toString());
        evt.setSessionId(accessor.getSessionId());
        evt.setLoggedAt(Instant.now());
        evt.setEventType(SocketTracingEnum.ERROR);

        evt.setErrorMessage(ex.getMessage());

        eventRepo.save(evt);
    }

    public String extractPayload(Object payload) {
        if (payload instanceof byte[]) {
            return new String((byte[]) payload, StandardCharsets.UTF_8);
        } else if (payload instanceof String) {
            return (String) payload;
        } else {
            try {
                return objectMapper.writeValueAsString(payload);
            } catch (JsonProcessingException e) {
                return null;
            }
        }
    }
}
