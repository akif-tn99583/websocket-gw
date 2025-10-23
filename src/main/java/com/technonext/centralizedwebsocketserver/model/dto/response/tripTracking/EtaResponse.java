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
public class EtaResponse {
    @JsonProperty("time_unit")
    private String timeUnit;
    @JsonProperty("distance_unit")
    private String distanceUnit;
    @JsonProperty("pick_up_eta")
    private Integer pickUpEta;
    @JsonProperty("drop_off_eta")
    private Integer dropOffEta;
    @JsonProperty("pick_up_distance")
    private Double pickUpDistance;
    @JsonProperty("drop_off_distance")
    private Double dropOffDistance;
    @JsonProperty("drop_off_distance_km")
    private Double dropOffDistanceKm;
}