package com.technonext.centralizedwebsocketserver.model.kafka.event;

import com.technonext.centralizedwebsocketserver.model.dto.response.CancelBiddingSessionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionCancelledEvent {
    private String sessionId;
    private CancelBiddingSessionResponse response;
}