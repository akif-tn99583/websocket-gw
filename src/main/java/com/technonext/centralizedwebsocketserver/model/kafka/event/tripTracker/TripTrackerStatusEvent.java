package com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.EtaResponse;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.FinalFareResponseDTO;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.PolylineResponseDTO;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.VehicleDTO;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TripTrackerStatusEvent {
    @JsonProperty("trip_id")
    private String tripId;
    @JsonProperty("trip_request_id")
    private String tripRequestId;
    @JsonProperty("trip_search_id")
    private String tripSearchId;
    @JsonProperty("user_id")
    private String userId;
    @JsonProperty("driver_id")
    private String driverId;
    @JsonProperty("trip_status")
    private TripStatus tripStatus;
    @JsonProperty("eta")
    private EtaResponse eta;
    @JsonProperty("polyline")
    private PolylineResponseDTO polyline;
    @JsonProperty("assigned_vehicle")
    private VehicleDTO assignedVehicle;
    @JsonProperty("collection_amount")
    private Double collectionAmount;
    @JsonProperty("user_fare")
    private FinalFareResponseDTO.User userFare;
}

