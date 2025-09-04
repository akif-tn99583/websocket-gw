package com.technonext.centralizedwebsocketserver.model.kafka.command;


import com.technonext.centralizedwebsocketserver.model.dto.request.BiddingSessionRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSessionCommand {
    private BiddingSessionRequest request;
}