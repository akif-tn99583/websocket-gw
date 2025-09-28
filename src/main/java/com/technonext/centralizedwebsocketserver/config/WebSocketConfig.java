package com.technonext.centralizedwebsocketserver.config;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.ChannelRegistration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Autowired
    private WebSocketChannelInterceptor channelInterceptor;

    // RabbitMQ connection properties
    @Value("${rabbitmq.stomp.host:localhost}")
    private String relayHost;

    @Value("${rabbitmq.stomp.port:61613}")
    private int relayPort;

    @Value("${rabbitmq.stomp.login:admin}")
    private String systemLogin;

    @Value("${rabbitmq.stomp.passcode:admin123}")
    private String systemPasscode;

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Replace SimpleBroker with RabbitMQ STOMP Relay
        config.enableStompBrokerRelay("/topic", "/queue")
                .setRelayHost(relayHost)
                .setRelayPort(relayPort)
                .setClientLogin("admin")
                .setClientPasscode("admin")
                .setSystemLogin(systemLogin)
                .setSystemPasscode(systemPasscode);
//                .setSystemHeartbeatSendInterval(20000)
//                .setSystemHeartbeatReceiveInterval(20000);

        // Application destination prefix (same as before)
        config.setApplicationDestinationPrefixes("/app");

        // User destination prefix for convertAndSendToUser (same as before)
        config.setUserDestinationPrefix("/user");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // WebSocket endpoint clients connect to (same as before)
        registry.addEndpoint("/ws").setAllowedOriginPatterns("*");
    }

    @Override
    public void configureClientInboundChannel(ChannelRegistration registration) {
        registration.interceptors(channelInterceptor);
    }
}