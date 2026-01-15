package com.technonext.centralizedwebsocketserver.model.dto.request.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.EtaResponse;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.PolylineResponseDTO;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class TripDirectionChangeRequest {
    @JsonProperty("trip_id")
    private String tripId;
    @JsonProperty("driver_id")
    private String driverId;
    @JsonProperty("eta")
    private EtaResponse eta;
    @JsonProperty("eta_with_polyline")
    private PolylineResponseDTO etaWithPolyline;
}
