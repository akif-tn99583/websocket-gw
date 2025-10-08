package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.kafka.producer.dae.DaePublisherService;
import com.technonext.centralizedwebsocketserver.model.dto.request.dae.DriverOnOffRequest;
import com.technonext.centralizedwebsocketserver.model.kafka.command.dae.DriverOnOffCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class DaeMessageController {

    private final DaePublisherService daePublisherService;

    /**
     * Handle driver on/off actions from WebSocket clients
     * Client sends to: /app/dae/driver-status
     */
    @MessageMapping("/dae/driver-status")
    public void handleDriverOnOff(@Payload DriverOnOffRequest request) {

        try {
            log.info("Received WebSocket driver on/off: status={} for driverId={} at eventTime={}",
                    request.getDriverAvailabilityStatus(), request.getDriverId(), request.getEventTime());

            // Basic validation
            if (request.getDriverId() == null || request.getDriverId().trim().isEmpty()) {
                log.warn("Missing driver ID in driver on/off request");
                return;
            }

            if (request.getDriverAvailabilityStatus() == null) {
                log.warn("Invalid driver availability status for driverId: {}", request.getDriverId());
                return;
            }

            // Create Kafka command
            DriverOnOffCommand command = DriverOnOffCommand.builder()
                    .driverId(request.getDriverId())
                    .driverAvailabilityStatus(request.getDriverAvailabilityStatus())
                    .eventTime(request.getEventTime())
                    .build();

            // Publish to Kafka - this will be consumed by DAE service
            daePublisherService.publishDriverOnOff(command);

            log.debug("Successfully published driver on/off to Kafka for driverId: {}", request.getDriverId());

        } catch (Exception e) {
            log.error("Failed to handle driver on/off for driverId: {}", request.getDriverId(), e);
        }
    }
}