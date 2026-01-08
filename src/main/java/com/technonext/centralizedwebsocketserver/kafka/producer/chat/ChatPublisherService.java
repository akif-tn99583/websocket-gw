package com.technonext.centralizedwebsocketserver.kafka.producer.chat;

import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.command.chat.MessageSentCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatPublisherService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish chat message command to Kafka
     * This will be consumed by Chat Service
     */
    public void publishChatMessage(MessageSentCommand command) {
        try {
            log.info("Publishing chat message command to Kafka: trip={}, sender={}, receiver={}",
                    command.getTripId(), command.getSenderId(), command.getReceiverId());

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(KafkaTopics.Chat.CHAT_MESSAGE_COMMAND, command);

            future.whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("Failed to publish chat message command: trip={}, sender={}",
                            command.getTripId(), command.getSenderId(), ex);
                } else {
                    log.debug("Successfully published chat message command: trip={}, offset={}",
                            command.getTripId(), result.getRecordMetadata().offset());
                }
            });

        } catch (Exception e) {
            log.error("Error publishing chat message command: trip={}, sender={}",
                    command.getTripId(), command.getSenderId(), e);
            throw new RuntimeException("Failed to publish chat message", e);
        }
    }
}