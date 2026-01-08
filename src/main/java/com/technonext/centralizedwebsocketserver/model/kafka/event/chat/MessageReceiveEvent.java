package com.technonext.centralizedwebsocketserver.model.kafka.event.chat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MessageReceiveEvent {
    private String tripId;
    private String senderId;
    private String receiverId;
    private String content;
    private String mediaUrl;
    private Instant sentAt;
    private Instant deliveredAt;
    private Instant readAt;
    private Boolean deleted;
}