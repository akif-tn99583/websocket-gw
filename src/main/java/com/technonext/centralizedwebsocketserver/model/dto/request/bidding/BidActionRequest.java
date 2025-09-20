package com.technonext.centralizedwebsocketserver.model.dto.request.bidding;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BidActionRequest {
    @JsonProperty("action")
    private String action;              // e.g. ACCEPT, REJECT, COUNTER
    @JsonProperty("counter_amount")
    private BigDecimal counterAmount;   // only applicable if action = COUNTER
    @JsonProperty("message")
    private String message;             // optional note or counter message
}
