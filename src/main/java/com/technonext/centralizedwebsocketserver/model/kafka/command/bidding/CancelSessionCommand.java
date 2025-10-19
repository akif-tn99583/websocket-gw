package com.technonext.centralizedwebsocketserver.model.kafka.command.bidding;


import com.technonext.centralizedwebsocketserver.model.dto.request.bidding.CancelBiddingSessionRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelSessionCommand {
    private String sessionId;
    private CancelBiddingSessionRequest request;
}