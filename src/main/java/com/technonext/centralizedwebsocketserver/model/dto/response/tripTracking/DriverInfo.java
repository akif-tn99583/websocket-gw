package com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DriverInfo {

    @JsonProperty("participant_id")
    private String participantId;

    @JsonProperty("full_name")
    private String fullName;

    @JsonProperty("mobile_number")
    private String mobileNumber;

    @JsonProperty("rating")
    private Double rating;

    @JsonProperty("profile_picture_path")
    private String profilePicturePath;

    @JsonProperty("current_latitude")
    private Double currentLatitude;

    @JsonProperty("current_longitude")
    private Double currentLongitude;

    @JsonProperty("total_ride")
    private String totalRide;

    @JsonProperty("assigned_vehicle")
    private VehicleDTO assignedVehicle;
}