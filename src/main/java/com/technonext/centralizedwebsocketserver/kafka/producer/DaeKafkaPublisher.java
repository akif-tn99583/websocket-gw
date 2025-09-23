package com.technonext.centralizedwebsocketserver.kafka.producer;

import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;

import com.technonext.centralizedwebsocketserver.model.dto.request.dae.DriverOnOffRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class DaeKafkaPublisher {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishDriverOnOffRequest(DriverOnOffRequest request) {
        try {
            log.info("Publishing driver on/off request to Kafka: driverId={}, status={}",
                    request.getDriverId(), request.getDriverAvailabilityStatus());

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(KafkaTopics.Dae.DRIVER_ON_OFF, request);

            future.whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("Failed to publish driver on/off request: driverId={}",
                            request.getDriverId(), ex);
                } else {
                    log.debug("Successfully published driver on/off request: driverId={}, offset={}",
                            request.getDriverId(), result.getRecordMetadata().offset());
                }
            });

        } catch (Exception e) {
            log.error("Error publishing driver on/off request: driverId={}",
                    request.getDriverId(), e);
            throw new RuntimeException("Failed to publish driver on/off request", e);
        }
    }
}
