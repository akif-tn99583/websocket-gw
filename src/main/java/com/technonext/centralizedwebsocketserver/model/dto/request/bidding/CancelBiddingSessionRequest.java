package com.technonext.centralizedwebsocketserver.model.dto.request.bidding;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CancelBiddingSessionRequest {
    @NotBlank
    private String cancellationReason;
}

