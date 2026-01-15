package com.technonext.centralizedwebsocketserver.interceptor;

import com.technonext.centralizedwebsocketserver.model.enums.socketTracingEnum.SocketTracingEnum;
import com.technonext.centralizedwebsocketserver.service.socketTracingService.SocketTracingService;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

@Component
public class WebSocketInboundEventInterceptor implements ChannelInterceptor {

    private final SocketTracingService socketTracingService;

    public WebSocketInboundEventInterceptor(SocketTracingService socketTracingService) {
        this.socketTracingService = socketTracingService;
    }

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);

        try {
            String sessionId = accessor.getSessionId();
            StompCommand command = accessor.getCommand();

            if (command == null) {
                return message;
            }

            switch (command) {
                case CONNECT:
                    socketTracingService.handleConnect(sessionId, accessor);
                    break;
                case DISCONNECT:
                    socketTracingService.handleDisconnect(sessionId);
                    break;
                case SEND:
                    String messagePayload = socketTracingService.extractPayload(message.getPayload());
                    socketTracingService.handleEvent(sessionId, SocketTracingEnum.MESSAGE_SENT, accessor, messagePayload);
                    break;
                case SUBSCRIBE:
                    socketTracingService.handleEvent(sessionId, SocketTracingEnum.SUBSCRIBED, accessor, null);
                    break;
                case UNSUBSCRIBE:
                    socketTracingService.handleEvent(sessionId, SocketTracingEnum.UNSUBSCRIBED, accessor, null);
                    break;
                default:
                    break;
            }
        } catch (Exception e) {
            socketTracingService.logError(accessor, e);
        }
        return message;
    }

}
