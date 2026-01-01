package com.technonext.centralizedwebsocketserver.testing;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
@Slf4j
public class TestController {

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final ObjectMapper objectMapper;

    /**
     * Simple endpoint: Send test message
     * POST /test/send
     */
    @PostMapping("/send")
    public ResponseEntity<String> sendTestMessage(@RequestBody TestMessage message) {
        try {
            kafkaTemplate.send("test.websocket.events", message);
            log.info("Test message published for: {}", message.getRecipient());
            return ResponseEntity.ok("Message sent to: " + message.getRecipient());

        } catch (Exception e) {
            log.error("Failed to send test message", e);
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }
}
