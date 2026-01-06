package com.technonext.centralizedwebsocketserver.service.rabbitmq;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitAdmin;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class RabbitQueueManager {

    private final RabbitAdmin rabbitAdmin;
    private final RabbitTemplate rabbitTemplate;

    public void purgeUserQueue(String username, String domain) {
        String queueName = "user." + username + "." + domain;

        try {
            // Check if queue exists first - avoids channel closure
            if (queueExists(queueName)) {
                rabbitAdmin.purgeQueue(queueName);
                log.info("Purged queue: {} for user: {}", queueName, username);
            } else {
                log.debug("Queue {} does not exist, skipping purge", queueName);
            }
        } catch (Exception e) {
            log.error("Failed to purge queue: {}", queueName, e);
        }
    }

    private boolean queueExists(String queueName) {
        try {
            rabbitTemplate.execute(channel -> {
                channel.queueDeclarePassive(queueName);
                return true;
            });
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}