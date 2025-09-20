package com.technonext.centralizedwebsocketserver.kafka.producer;

import com.technonext.centralizedwebsocketserver.constants.BiddingKafkaTopics;

import com.technonext.centralizedwebsocketserver.model.kafka.command.bidding.BidActionCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class BiddingKafkaPublisherService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish bid action command to Kafka
     * This will be consumed by BidConsumer in the bidding service
     */
    public void publishBidAction(BidActionCommand command) {
        try {
            log.info("Publishing bid action command to Kafka: bid={}, participant={}, action={}",
                    command.getBidId(), command.getParticipantId(), command.getRequest().getAction());

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(BiddingKafkaTopics.BID_ACTION, command);

            future.whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("Failed to publish bid action command: bid={}, participant={}",
                            command.getBidId(), command.getParticipantId(), ex);
                } else {
                    log.debug("Successfully published bid action command: bid={}, offset={}",
                            command.getBidId(), result.getRecordMetadata().offset());
                }
            });

        } catch (Exception e) {
            log.error("Error publishing bid action command: bid={}, participant={}",
                    command.getBidId(), command.getParticipantId(), e);
            throw new RuntimeException("Failed to publish bid action", e);
        }
    }
}