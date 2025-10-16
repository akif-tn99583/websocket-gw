package com.technonext.centralizedwebsocketserver.kafka.consumer.tripTracker;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.ParticipantEvent;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.ParticipantEventType;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.ParticipantSource;
import com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker.TripTrackerDriverLocationEvent;
import com.technonext.centralizedwebsocketserver.service.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class TripTrackerDriverLocationConsumer {

    private final WebSocketService webSocketService;
    private final ObjectMapper objectMapper;

    @KafkaListener(topics = KafkaTopics.TripTracker.TRIP_TRACKER_DRIVER_LOCATION_EVENTS)
    public void handleTripTrackerLocationEvent(@Payload String eventJson) throws JsonProcessingException {

        log.info("received {}", eventJson);
        TripTrackerDriverLocationEvent tripTrackerDriverLocationEvent
                = objectMapper.readValue(eventJson, TripTrackerDriverLocationEvent.class);

        if (eligibleToSendLocation(tripTrackerDriverLocationEvent)) {
            Object tripIdObj = tripTrackerDriverLocationEvent.getLocationContext().get("trip_id");
            String tripId = tripIdObj != null ? tripIdObj.toString() : null;

            if (tripId != null) {
                webSocketService.sendToTopic(
                        "/topic/trip." + tripId + ".location",
                        tripTrackerDriverLocationEvent
                );
            } else {
                log.warn("Trip ID missing in location context for event: {}", tripTrackerDriverLocationEvent);
            }
        }
        log.info("sent trip tracker driver location event");

    }

    private boolean eligibleToSendLocation(TripTrackerDriverLocationEvent tripTrackerDriverLocationEvent) {
        return tripTrackerDriverLocationEvent.getSource().equals(ParticipantSource.DRIVER)
                && tripTrackerDriverLocationEvent.getEventType().equals(ParticipantEventType.TRIP);
    }
}
