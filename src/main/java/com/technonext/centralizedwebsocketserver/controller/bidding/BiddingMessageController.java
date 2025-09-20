package com.technonext.centralizedwebsocketserver.controller.bidding;

import com.technonext.centralizedwebsocketserver.kafka.producer.BiddingKafkaPublisherService;
import com.technonext.centralizedwebsocketserver.model.dto.request.bidding.BidActionRequest;
import com.technonext.centralizedwebsocketserver.model.kafka.command.bidding.BidActionCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class BiddingMessageController {

    private final BiddingKafkaPublisherService biddingKafkaPublisherService;

    /**
     * Handle bid actions from WebSocket clients
     * Client sends to: /app/bid/{bidId}/action/{participantId}
     */
    @MessageMapping("/bid/{bidId}/action/{participantId}")
    public void handleBidAction(
            @DestinationVariable String bidId,
            @DestinationVariable String participantId,
            @Payload BidActionRequest request) {

        try {
            log.info("Received WebSocket bid action: {} for bid: {} from participant: {}",
                    request.getAction(), bidId, participantId);

            // Basic validation
            if (request.getAction() == null || request.getAction().trim().isEmpty()) {
                log.warn("Invalid bid action request from participant: {}", participantId);
                return;
            }

            if (participantId == null || participantId.trim().isEmpty()) {
                log.warn("Missing participant ID in bid action request");
                return;
            }

            // Create Kafka command
            BidActionCommand command = BidActionCommand.builder()
                    .bidId(bidId)
                    .participantId(participantId)
                    .request(request)
                    .build();

            // Publish to Kafka - this will be consumed by BidConsumer in bidding service
            biddingKafkaPublisherService.publishBidAction(command);

            log.debug("Successfully published bid action to Kafka for bid: {}", bidId);

        } catch (Exception e) {
            log.error("Failed to handle bid action for bid: {} by participant: {}", bidId, participantId, e);
        }
    }
}