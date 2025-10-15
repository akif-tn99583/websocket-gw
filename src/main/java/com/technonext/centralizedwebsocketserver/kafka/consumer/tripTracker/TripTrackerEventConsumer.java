package com.technonext.centralizedwebsocketserver.kafka.consumer.tripTracker;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.dto.request.tripTracker.TripSubscriptionRequest;
import com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker.TripTrackerStatusEvent;
import com.technonext.centralizedwebsocketserver.service.WebSocketService;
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

    @KafkaListener(topics = KafkaTopics.TripTracker.TRIP_TRACKER_STATUS_EVENTS)
    public void handleTripTrackerStatusEvent(@Payload String eventJson) throws JsonProcessingException {
        log.info("received {}", eventJson);
        TripTrackerStatusEvent tripTrackerStatusEvent = objectMapper.readValue(eventJson, TripTrackerStatusEvent.class);

        TripSubscriptionRequest tripSubscriptionRequest = getTripSubscriptionRequest(tripTrackerStatusEvent);

        log.info("sending trip subscription request {}", tripSubscriptionRequest);
        webSocketService.sendToUser(tripTrackerStatusEvent.getUserId(), "/queue/trip", tripSubscriptionRequest);
        webSocketService.sendToUser(tripTrackerStatusEvent.getDriverId(), "/queue/trip", tripSubscriptionRequest);

        log.info("Received trip tracker event for tripId: {}, for status: {}", tripTrackerStatusEvent.getTripId(),
                tripTrackerStatusEvent.getTripStatus());
        // Send the event to the WebSocket recipient
        webSocketService.sendToTopic("/topic/trip." + tripTrackerStatusEvent.getTripId() + ".status", tripTrackerStatusEvent);

    }

    private static TripSubscriptionRequest getTripSubscriptionRequest(TripTrackerStatusEvent event) {
        return TripSubscriptionRequest.builder()
                .tripId(event.getTripId())
                .tripRequestId(event.getTripRequestId())
                .tripStatus(event.getTripStatus())
                .userId(event.getUserId())
                .driverId(event.getDriverId())
                .build();
    }

}
