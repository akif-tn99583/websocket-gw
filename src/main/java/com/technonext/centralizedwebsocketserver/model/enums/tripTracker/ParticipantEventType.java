package com.technonext.centralizedwebsocketserver.model.enums.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ParticipantEventType {
    @JsonProperty("trip") TRIP,
    @JsonProperty("app") APP,
    @JsonProperty("ops") OPS,
    @JsonProperty("online") ONLINE
}
