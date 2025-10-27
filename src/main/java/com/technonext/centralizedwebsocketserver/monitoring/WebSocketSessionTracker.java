package com.technonext.centralizedwebsocketserver.monitoring;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Gauge;
import io.micrometer.core.instrument.MeterRegistry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionConnectEvent;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;
import org.springframework.web.socket.messaging.SessionSubscribeEvent;
import org.springframework.web.socket.messaging.SessionUnsubscribeEvent;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

@Component
@Slf4j
public class WebSocketSessionTracker {

    private final AtomicInteger activeConnections = new AtomicInteger(0);
    private final AtomicInteger totalConnections = new AtomicInteger(0);
    private final AtomicInteger totalDisconnections = new AtomicInteger(0);
    private final AtomicInteger activeSubscriptions = new AtomicInteger(0);

    // Track sessions: sessionId -> username
    private final Map<String, String> activeSessions = new ConcurrentHashMap<>();

    // Track subscriptions per destination
    private final Map<String, AtomicInteger> subscriptionsByDestination = new ConcurrentHashMap<>();

    private final Counter connectCounter;
    private final Counter disconnectCounter;
    private final Counter subscribeCounter;
    private final Counter unsubscribeCounter;

    public WebSocketSessionTracker(MeterRegistry meterRegistry) {
        // Register gauges for active metrics
        Gauge.builder("websocket.connections.active", activeConnections, AtomicInteger::get)
                .description("Number of active WebSocket connections")
                .register(meterRegistry);

        Gauge.builder("websocket.subscriptions.active", activeSubscriptions, AtomicInteger::get)
                .description("Number of active subscriptions")
                .register(meterRegistry);

        Gauge.builder("websocket.sessions.active", activeSessions, Map::size)
                .description("Number of active user sessions")
                .register(meterRegistry);

        // Register counters for totals
        this.connectCounter = Counter.builder("websocket.connections.total")
                .description("Total WebSocket connections")
                .register(meterRegistry);

        this.disconnectCounter = Counter.builder("websocket.disconnections.total")
                .description("Total WebSocket disconnections")
                .register(meterRegistry);

        this.subscribeCounter = Counter.builder("websocket.subscriptions.total")
                .description("Total subscriptions")
                .register(meterRegistry);

        this.unsubscribeCounter = Counter.builder("websocket.unsubscriptions.total")
                .description("Total unsubscriptions")
                .register(meterRegistry);
    }

    @EventListener
    public void handleSessionConnect(SessionConnectEvent event) {
        String sessionId = event.getMessage().getHeaders().get("simpSessionId", String.class);

        activeConnections.incrementAndGet();
        totalConnections.incrementAndGet();
        connectCounter.increment();

        log.info("WebSocket connected: sessionId={}, active={}",
                sessionId, activeConnections.get());
    }

    @EventListener
    public void handleSessionDisconnect(SessionDisconnectEvent event) {
        String sessionId = event.getSessionId();
        String username = activeSessions.remove(sessionId);

        activeConnections.decrementAndGet();
        totalDisconnections.incrementAndGet();
        disconnectCounter.increment();

        log.info("WebSocket disconnected: sessionId={}, username={}, active={}",
                sessionId, username, activeConnections.get());
    }

    @EventListener
    public void handleSessionSubscribe(SessionSubscribeEvent event) {
        String sessionId = event.getMessage().getHeaders().get("simpSessionId", String.class);
        String destination = event.getMessage().getHeaders().get("simpDestination", String.class);
        String username = event.getUser() != null ? event.getUser().getName() : "anonymous";

        activeSessions.put(sessionId, username);
        activeSubscriptions.incrementAndGet();
        subscribeCounter.increment();

        // Track subscriptions by destination
        subscriptionsByDestination
                .computeIfAbsent(destination, k -> new AtomicInteger(0))
                .incrementAndGet();

        log.debug("WebSocket subscribed: sessionId={}, username={}, destination={}",
                sessionId, username, destination);
    }

    @EventListener
    public void handleSessionUnsubscribe(SessionUnsubscribeEvent event) {
        String sessionId = event.getMessage().getHeaders().get("simpSessionId", String.class);
        String destination = event.getMessage().getHeaders().get("simpDestination", String.class);

        activeSubscriptions.decrementAndGet();
        unsubscribeCounter.increment();

        if (destination != null) {
            AtomicInteger count = subscriptionsByDestination.get(destination);
            if (count != null) {
                count.decrementAndGet();
            }
        }

        log.debug("WebSocket unsubscribed: sessionId={}, destination={}",
                sessionId, destination);
    }

    // Public getters for metrics endpoint
    public int getActiveConnections() {
        return activeConnections.get();
    }

    public int getTotalConnections() {
        return totalConnections.get();
    }

    public int getTotalDisconnections() {
        return totalDisconnections.get();
    }

    public int getActiveSubscriptions() {
        return activeSubscriptions.get();
    }

//    public int getActiveSessions() {
//        return activeSessions.size();
//    }

    public Map<String, String> getActiveSessions() {
        return Map.copyOf(activeSessions);
    }

    public Map<String, Integer> getSubscriptionsByDestination() {
        Map<String, Integer> result = new ConcurrentHashMap<>();
        subscriptionsByDestination.forEach((dest, count) ->
                result.put(dest, count.get())
        );
        return result;
    }
}