package com.technonext.centralizedwebsocketserver.model.kafka.event.bidding;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionTimeoutEvent {
    private String sessionId;
    private LocalDateTime timeoutAt;
    private List<String> affectedParticipants;
    private String reason;
}