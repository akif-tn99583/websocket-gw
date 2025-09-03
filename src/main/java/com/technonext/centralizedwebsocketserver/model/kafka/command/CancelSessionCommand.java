package com.technonext.centralizedwebsocketserver.model.kafka.command;


import com.technonext.centralizedwebsocketserver.model.dto.request.CancelBiddingSessionRequest;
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