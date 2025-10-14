package com.technonext.centralizedwebsocketserver.model.dto.request.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TripSubscriptionRequest {
    @JsonProperty("trip_id")
    private String tripId;
    @JsonProperty("trip_request_id")
    private String tripRequestId;
    @JsonProperty("trip_status")
    private TripStatus tripStatus;
    @JsonProperty("user_id")
    private String userId;
    @JsonProperty("driver_id")
    private String driverId;
}
