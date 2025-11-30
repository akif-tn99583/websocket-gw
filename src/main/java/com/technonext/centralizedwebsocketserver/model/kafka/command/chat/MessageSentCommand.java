package com.technonext.centralizedwebsocketserver.model.kafka.command.chat;

import com.technonext.centralizedwebsocketserver.model.enums.chat.MessageType;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MessageSentCommand {

    private String tripId;


    private String senderId;

    private String receiverId;

//    private String recipientToken;

    private MessageType messageType; // TEXT, IMAGE, VOICE, TEMPLATE

    private String messageTemplatePid;

    private String content;

    private String fileName; // file.getOriginalFilename()
    private String contentType; // file.getContentType()
    private String file; //multipart file -> Base64 encoded file

    private Instant sentAt;

    private Instant deliveredAt;
    private Instant readAt;
}

