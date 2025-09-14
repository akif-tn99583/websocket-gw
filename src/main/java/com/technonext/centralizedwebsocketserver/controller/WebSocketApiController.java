package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.service.WebSocketMessageService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/websocket")
public class WebSocketApiController {

    private final WebSocketMessageService webSocketService;

    public WebSocketApiController(WebSocketMessageService webSocketService) {
        this.webSocketService = webSocketService;
    }

    @PostMapping("/send/{userId}")
    public ResponseEntity<String> sendToUser(@PathVariable String userId,
                                             @RequestBody String message) {
        webSocketService.sendNotificationToUser(userId, message);
        return ResponseEntity.ok("Message sent to user: " + userId);
    }

    @PostMapping("/broadcast")
    public ResponseEntity<String> broadcast(@RequestBody String message) {
        webSocketService.broadcastToAll(message);
        return ResponseEntity.ok("Message broadcasted");
    }

    @GetMapping("/active-users")
    public ResponseEntity<Set<String>> getActiveUsers() {
        return ResponseEntity.ok(webSocketService.getActiveUsers());
    }
}