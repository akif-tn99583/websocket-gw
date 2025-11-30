package com.technonext.centralizedwebsocketserver.model.dto.request.chat;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.enums.chat.MessageType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SendChatMessageRequest {

    @JsonProperty("trip_id")
    private String tripId;

    @JsonProperty("sender_id")
    private String senderId;

    @JsonProperty("receiver_id")
    private String receiverId;

    @JsonProperty("message_type")
    private MessageType messageType; // TEXT, IMAGE, VOICE, TEMPLATE

    @JsonProperty("message_template_pid")
    private String messageTemplatePid;

    @JsonProperty("content")
    private String content;

    @JsonProperty("file_name")
    private String fileName;

    @JsonProperty("content_type")
    private String contentType;

    @JsonProperty("file")
    private String file; // Base64 encoded file

    @JsonProperty("sent_at")
    private Instant sentAt;

    @JsonProperty("delivered_at")
    private Instant deliveredAt;

    @JsonProperty("read_at")
    private Instant readAt;
}