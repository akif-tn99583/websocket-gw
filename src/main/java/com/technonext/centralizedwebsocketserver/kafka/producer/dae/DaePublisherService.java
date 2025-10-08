package com.technonext.centralizedwebsocketserver.kafka.producer.dae;

import com.technonext.centralizedwebsocketserver.constants.KafkaTopics;
import com.technonext.centralizedwebsocketserver.model.kafka.command.dae.DriverOnOffCommand;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class DaePublisherService {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    /**
     * Publish driver on/off command to Kafka
     * This will be consumed by DAE service
     */
    public void publishDriverOnOff(DriverOnOffCommand command) {
        try {
            log.info("Publishing driver on/off command to Kafka: driverId={}, status={}, eventTime={}",
                    command.getDriverId(), command.getDriverAvailabilityStatus(), command.getEventTime());

            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(KafkaTopics.DAE.DRIVER_ON_OFF_TOPIC, command);

            future.whenComplete((result, ex) -> {
                if (ex != null) {
                    log.error("Failed to publish driver on/off command: driverId={}, status={}",
                            command.getDriverId(), command.getDriverAvailabilityStatus(), ex);
                } else {
                    log.debug("Successfully published driver on/off command: driverId={}, offset={}",
                            command.getDriverId(), result.getRecordMetadata().offset());
                }
            });

        } catch (Exception e) {
            log.error("Error publishing driver on/off command: driverId={}, status={}",
                    command.getDriverId(), command.getDriverAvailabilityStatus(), e);
            throw new RuntimeException("Failed to publish driver on/off", e);
        }
    }
}