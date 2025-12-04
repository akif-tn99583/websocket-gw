package com.technonext.centralizedwebsocketserver.config;

import com.technonext.centralizedwebsocketserver.interceptor.WebSocketAuthInterceptor;
import com.technonext.centralizedwebsocketserver.interceptor.WebSocketInboundEventInterceptor;
import com.technonext.centralizedwebsocketserver.interceptor.WebSocketOutboundInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
@RequiredArgsConstructor
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Value("${stomp.relay.host:localhost}")
    private String relayHost;

    @Value("${stomp.relay.port:61613}")
    private Integer relayPort;

    // Interceptors - ORDER MATTERS!
    private final WebSocketAuthInterceptor webSocketAuthInterceptor;  // ← NEW: Auth first
    private final WebSocketInboundEventInterceptor webSocketInboundEventInterceptor;
    private final WebSocketOutboundInterceptor webSocketOutboundInterceptor;


    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Client can subscribe to /topic and /queue
        config.enableStompBrokerRelay("/topic", "/queue")
                .setRelayHost(relayHost)
                .setRelayPort(relayPort)
                .setClientLogin("guest")
                .setClientPasscode("guest")
                .setSystemLogin("guest")
                .setSystemPasscode("guest");
        config.setApplicationDestinationPrefixes("/app");
        //config.setUserDestinationPrefix("/user"); // required for convertAndSendToUser
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // WebSocket endpoint clients connect to
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*");
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        // CRITICAL: Order matters - Auth MUST be first
        registration.interceptors(
                webSocketAuthInterceptor,              // 1. Authenticate & set principal
                webSocketInboundEventInterceptor       // 2. Log events with authenticated userId
        );
    }

    @Override
    public void configureClientOutboundChannel(ChannelRegistration registration) {
        registration.interceptors(webSocketOutboundInterceptor);
    }
}