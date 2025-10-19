package com.technonext.centralizedwebsocketserver.model.enums.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ParticipantSource {
    @JsonProperty("driver") DRIVER,
    @JsonProperty("user") USER;
}
