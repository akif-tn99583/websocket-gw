package com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.Category;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.LocationType;
import com.technonext.centralizedwebsocketserver.model.enums.tripTracker.Source;
import lombok.*;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TripTrackerLocationDTO {

    @JsonProperty("location_type")
    private LocationType locationType; // e.g. SOURCE, PICKUP, DROP, DESTINATION, STOPPAGE

    @JsonProperty("latitude")
    private Double latitude;

    @JsonProperty("longitude")
    private Double longitude;

    @JsonProperty("address")
    private String address;

    @JsonProperty("geocode_name")
    private String geocodeName;

    @JsonProperty("category")
    private Category category;

    @JsonProperty("source")
    private Source source;

    @JsonProperty("accuracy")
    private String accuracy;

    @JsonProperty("place_id")
    private String placeId;

    @JsonProperty("stoppage_order")
    private Integer stoppageOrder;

    @JsonProperty("completed")
    private Boolean completed;

    @JsonProperty("completed_at")
    private Instant completedAt;

    @JsonProperty("completed_from_latitude")
    private Double completedFromLatitude;

    @JsonProperty("completed_from_longitude")
    private Double completedFromLongitude;
}