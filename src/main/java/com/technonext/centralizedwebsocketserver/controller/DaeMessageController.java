package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.kafka.producer.DaeKafkaPublisher;
import com.technonext.centralizedwebsocketserver.model.dto.request.dae.DriverOnOffRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class DaeMessageController {
    private final DaeKafkaPublisher daeKafkaPublisher;

    @MessageMapping("/driver/availability")
    public void handleDriverAvailability(@Payload DriverOnOffRequest request) {
        try {
            log.info("Received driver availability update: driverId={}, status={}",
                    request.getDriverId(), request.getDriverAvailabilityStatus());

            daeKafkaPublisher.publishDriverOnOffRequest(request);

            log.debug("Successfully published driver availability update to Kafka for driver: {}",
                    request.getDriverId());

        } catch (Exception e) {
            log.error("Failed to handle driver availability update for driver: {}",
                    request.getDriverId(), e);
        }
    }
}
