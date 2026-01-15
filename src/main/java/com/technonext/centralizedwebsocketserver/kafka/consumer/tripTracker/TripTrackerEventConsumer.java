package com.technonext.centralizedwebsocketserver.kafka.consumer.tripTracker;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.TripStatus;
import com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker.TripTrackerStatusEvent;
import com.technonext.centralizedwebsocketserver.service.rabbitmq.RabbitQueueManager;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripTrackerEventConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;
    private final RabbitQueueManager rabbitQueueManager;

    @KafkaListener(topics = KafkaTopics.TripTracker.TRIP_TRACKER_STATUS_EVENTS)
    public void handleTripTrackerStatusEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("received {}", eventJson);
        TripTrackerStatusEvent tripTrackerStatusEvent = objectMapper.readValue(eventJson, TripTrackerStatusEvent.class);

        log.info("sending trip tracker status event {}", tripTrackerStatusEvent);
        webSocketService.sendToUser(tripTrackerStatusEvent.getUserId(), "/queue/trip", tripTrackerStatusEvent);
        webSocketService.sendToUser(tripTrackerStatusEvent.getDriverId(), "/queue/trip", tripTrackerStatusEvent);

        log.info("Received trip tracker event for tripId: {}, for status: {}", tripTrackerStatusEvent.getTripId(),
                tripTrackerStatusEvent.getTripStatus());
        // Send the event to the WebSocket recipient
        webSocketService.sendToTopic("/topic/trip." + tripTrackerStatusEvent.getTripId() + ".status", tripTrackerStatusEvent);

        // Purge queues on session end events (for drivers)
        if (shouldPurgeQueue(tripTrackerStatusEvent.getTripStatus())) {
//            log.info("Purging queues for driver: {} due to event: {}", event.getRecipient(), event.getEventType());
            rabbitQueueManager.purgeUserQueue(tripTrackerStatusEvent.getUserId(), "trip");
            rabbitQueueManager.purgeUserQueue(tripTrackerStatusEvent.getDriverId(), "trip");

        }

    }

    private boolean shouldPurgeQueue(TripStatus tripStatus) {
        return  TripStatus.CANCELLED.equals(tripStatus) ||
                TripStatus.CASH_COLLECTED.equals(tripStatus);
    }

}
