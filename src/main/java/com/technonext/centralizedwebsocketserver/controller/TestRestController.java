package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.model.dto.request.TestMessageRequest;
import com.technonext.centralizedwebsocketserver.service.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/test")
@RequiredArgsConstructor
@Slf4j
public class TestRestController {

    private final WebSocketService webSocketService;

    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendTestMessage(@RequestBody TestMessageRequest request) {
        try {
            log.info("Sending test message to list: {} with message: {}", request.getListNo(), request.getMessage());

            // Use listNo as username for queue routing
            String username = String.valueOf(request.getListNo());

            Map<String, Object> payload = new HashMap<>();
            payload.put("list_no", request.getListNo());
            payload.put("message", request.getMessage());
            payload.put("timestamp", System.currentTimeMillis());

            webSocketService.sendToUser(username, "/queue/test", payload);

            Map<String, Object> response = new HashMap<>();
            response.put("status", "success");
            response.put("sent_to_list", request.getListNo());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            log.error("Failed to send test message", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("status", "error");
            errorResponse.put("message", e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }
}