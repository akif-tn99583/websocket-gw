package com.technonext.centralizedwebsocketserver.model.kafka.event.bidding;

import com.technonext.centralizedwebsocketserver.model.dto.response.bidding.BiddingSessionDetailsResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionNotificationEvent {
    private String sessionId;
    private String recipient; // userId to send notification to
    private String eventType; // SESSION_CREATED, SESSION_CANCELLED, SESSION_EXTENDED, etc.
    private BiddingSessionDetailsResponse payload; // Full session details for user
}