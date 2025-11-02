package com.technonext.centralizedwebsocketserver.interceptor;

import com.technonext.centralizedwebsocketserver.model.enums.socketTracingEnum.SocketTracingEnum;
import com.technonext.centralizedwebsocketserver.service.socketTracingService.SocketTracingService;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.stereotype.Component;

@Component
public class WebSocketOutboundInterceptor implements ChannelInterceptor {

    private final SocketTracingService socketTracingService;

    public WebSocketOutboundInterceptor(SocketTracingService socketTracingService) {
        this.socketTracingService = socketTracingService;
    }

    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(message);

        try {
            if (accessor.getDestination() != null) {
                String messagePayload = socketTracingService.extractPayload(message.getPayload());
                socketTracingService.handleEvent(accessor.getSessionId(), SocketTracingEnum.MESSAGE_RECEIVED, accessor, messagePayload);
            }
        } catch (Exception e) {
            socketTracingService.logError(accessor, e);
        }

        return message;
    }
}
