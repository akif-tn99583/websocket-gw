package com.technonext.centralizedwebsocketserver.model.kafka.command.bidding;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.dto.request.bidding.BidActionRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidActionCommand {

    @JsonProperty("bid_id")
    private String bidId;
    @JsonProperty("participant_id")
    private String participantId;
    @JsonProperty("request")
    private BidActionRequest request;
}