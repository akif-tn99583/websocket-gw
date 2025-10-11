package com.technonext.centralizedwebsocketserver.model.enums.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ServiceType {
    @JsonProperty("car") CAR,
    @JsonProperty("bike") BIKE,
    @JsonProperty("cng")  CNG,
    @JsonProperty("walker") WALKER,
    @JsonProperty("cyclist") CYCLIST
}
