package com.technonext.centralizedwebsocketserver.model.kafka.event.bidding;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DriversAddedEvent {
    private String sessionId;
    private List<String> addedDriverIds;
    private String message;
}