package com.technonext.centralizedwebsocketserver.model.kafka.event.bidding;

import com.technonext.centralizedwebsocketserver.model.dto.response.bidding.BidResponse;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidActivityEvent {
    private String sessionId;
    private BidResponse response; // Contains everything needed
}