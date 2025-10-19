package com.technonext.centralizedwebsocketserver.model.dto.request.dae;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.enums.dae.DriverAvailabilityStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriverOnOffRequest {

    @JsonProperty("driver_id")
    private String driverId;

    @JsonProperty("driver_availability_status")
    private DriverAvailabilityStatus driverAvailabilityStatus;

    @JsonProperty("event_time")
    private Instant eventTime;
}