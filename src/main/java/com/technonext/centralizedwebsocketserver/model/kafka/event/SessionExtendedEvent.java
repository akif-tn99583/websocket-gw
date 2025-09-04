package com.technonext.centralizedwebsocketserver.model.kafka.event;


import com.technonext.centralizedwebsocketserver.model.dto.response.ExtendBiddingSessionResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SessionExtendedEvent {
    private String sessionId;
    private ExtendBiddingSessionResponse response;
}