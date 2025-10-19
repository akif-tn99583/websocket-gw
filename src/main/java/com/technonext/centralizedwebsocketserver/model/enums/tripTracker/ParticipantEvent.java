package com.technonext.centralizedwebsocketserver.model.enums.tripTracker;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum ParticipantEvent {
    @JsonProperty("start") START,
    @JsonProperty("end") END,
    @JsonProperty("stoppage-added") STOPPAGE_ADDED,
    @JsonProperty("way-point-reached") WAY_POINT_REACHED,
    @JsonProperty("routed-deviation") ROUTE_DEVIATION,
    @JsonProperty("end+5") END_PLUS_5,
    @JsonProperty("withdrawal") WITHDRAWAL,
    @JsonProperty("earning") EARNING,
    @JsonProperty("profile-update") PROFILE_UPDATE,
    @JsonProperty("payment-method-update") PAYMENT_METHOD_UPDATE,
    @JsonProperty("fleet-op") FLEET_OP,
    @JsonProperty("online") ONLINE,
    @JsonProperty("offline") OFFLINE,
    @JsonProperty("other") OTHER,
    @JsonProperty("onboarding") ONBOARDING,
    @JsonProperty("subscription") SUBSCRIPTION,
    @JsonProperty("accounting") ACCOUNTING,
    @JsonProperty("move") MOVE,
    @JsonProperty("stop") STOP,
    @JsonProperty("accelerate") ACCELERATE,
    @JsonProperty("decelerate") DECELERATE,
    @JsonProperty("accident") ACCIDENT,
    @JsonProperty("sudden-break") SUDDEN_BREAK,
    @JsonProperty("direction-change") DIRECTION_CHANGE
}
