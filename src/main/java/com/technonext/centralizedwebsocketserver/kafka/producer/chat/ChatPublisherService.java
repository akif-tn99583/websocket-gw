package com.technonext.centralizedwebsocketserver.kafka.producer.chat;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.command.chat.MessageSentCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatPublisherService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public void publishChatMessage(MessageSentCommand command) {
        try {
            String payload = objectMapper.writeValueAsString(command);
            kafkaTemplate.send(KafkaTopics.Chat.CHAT_MESSAGE_COMMAND, payload);
            log.info("Published chat message command for trip: {} from sender: {}",
                    command.getTripId(), command.getSenderId());
        } catch (Exception e) {
            log.error("Failed to publish chat message command for trip: {}",
                    command.getTripId(), e);
        }
    }
}