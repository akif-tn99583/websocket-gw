package com.technonext.centralizedwebsocketserver.model.kafka.command.dae;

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
public class DriverOnOffCommand {
    private String driverId;
    private DriverAvailabilityStatus driverAvailabilityStatus;
    private Instant eventTime;
}