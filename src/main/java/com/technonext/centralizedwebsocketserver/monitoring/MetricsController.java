package com.technonext.centralizedwebsocketserver.monitoring;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/metrics")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MetricsController {

    private final MetricsService metricsService;

    /**
     * Get all metrics (WebSocket + JVM + System)
     * GET /api/metrics
     */
    @GetMapping
    public ResponseEntity<Map<String, Object>> getAllMetrics() {
        return ResponseEntity.ok(metricsService.getAllMetrics());
    }

    /**
     * Get only WebSocket metrics
     * GET /api/metrics/websocket
     */
    @GetMapping("/websocket")
    public ResponseEntity<Map<String, Object>> getWebSocketMetrics() {
        return ResponseEntity.ok(metricsService.getWebSocketMetrics());
    }

    /**
     * Get only JVM metrics
     * GET /api/metrics/jvm
     */
    @GetMapping("/jvm")
    public ResponseEntity<Map<String, Object>> getJvmMetrics() {
        return ResponseEntity.ok(metricsService.getJvmMetrics());
    }

    /**
     * Get only System metrics
     * GET /api/metrics/system
     */
    @GetMapping("/system")
    public ResponseEntity<Map<String, Object>> getSystemMetrics() {
        return ResponseEntity.ok(metricsService.getSystemMetrics());
    }
}