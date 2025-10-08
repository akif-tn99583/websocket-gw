package com.technonext.centralizedwebsocketserver.model.dto.response.bidding;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExtendBiddingSessionResponse {
    private String sessionId;
    private Instant oldTimeoutAt;
    private Instant newTimeoutAt;
    private Integer additionalMinutes;
    private String message;
}
