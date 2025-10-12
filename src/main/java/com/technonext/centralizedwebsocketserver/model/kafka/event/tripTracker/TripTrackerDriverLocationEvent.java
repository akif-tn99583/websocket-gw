package com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TripTrackerDriverLocationEvent {
    @JsonProperty("participant_id")
    private String participantId;

    private Location location;

    private String timestamp;

    private ParticipantEvent event;

    @JsonProperty("event_type")
    private ParticipantEventType eventType;

    private ParticipantSource source;

    @JsonProperty("service_type")
    private ServiceType serviceType;

    @JsonProperty("service_option")
    private ServiceOption serviceOption;

    @JsonProperty("location_context")
    private Map<String, Object> locationContext;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Location {
        private double latitude;
        private double longitude;
        private String speed;
        private int direction;
        private double altitude;

        @JsonProperty("h3_index")
        private String h3Index;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class LocationContext {
        @JsonProperty("trip_id")
        private String tripId;
    }
}
