package com.technonext.centralizedwebsocketserver.model.dto.request.bidding;


import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ExtendBiddingSessionRequest {
    @NotNull
    @Min(1)
    private Integer additionalMinutes;
}