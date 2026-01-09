package com.technonext.centralizedwebsocketserver.model.kafka.event.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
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
    @JsonProperty("trip_id")
    private String tripId;
    @JsonProperty("sender_id")
    private String senderId;
    @JsonProperty("receiver_id")
    private String receiverId;
    @JsonProperty("content")
    private String content;
    @JsonProperty("media_url")
    private String mediaUrl;
    @JsonProperty("sent_at")
    private Instant sentAt;
    @JsonProperty("delivered_at")
    private Instant deliveredAt;
    @JsonProperty("read_at")
    private Instant readAt;
    @JsonProperty("deleted")
    private Boolean deleted;
}