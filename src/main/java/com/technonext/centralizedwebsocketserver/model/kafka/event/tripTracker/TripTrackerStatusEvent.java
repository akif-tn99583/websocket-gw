package com.technonext.centralizedwebsocketserver.model.kafka.event.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.UserDetailsResponse;
import com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking.*;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.TripStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
    @JsonProperty("sub_trip_status")
    private String subTripStatus;

    @JsonProperty("stoppage_order")
    private Integer stoppageOrder;
    @JsonProperty("next_stop")
    private Integer nextStop;
    @JsonProperty("pre_waiting_time")
    private Integer preWaitingTime;
    @JsonProperty("routes_name")
    private List<RouteNameDTO> routesName;

    @JsonProperty("eta")
    private EtaResponse eta;
    @JsonProperty("eta_with_polyline")
    private PolylineResponseDTO etaWithPolyline;
    @JsonProperty("assigned_vehicle")
    private VehicleDTO assignedVehicle;
    @JsonProperty("collection_amount")
    private Double collectionAmount;
    @JsonProperty("user_fare")
    private FinalFareResponseDTO.User userFare;
    @JsonProperty("new_fare")
    private Double newFare;
    @JsonProperty("final_agreed_fare")
    private Double finalAgreedFare;
    @JsonProperty("locations")
    private List<TripTrackerLocationDTO> locations;
    @JsonProperty("user_info")
    private UserDetailsResponse userInfo;
    @JsonProperty("driver_info")
    private DriverInfo driverInfo;
}

