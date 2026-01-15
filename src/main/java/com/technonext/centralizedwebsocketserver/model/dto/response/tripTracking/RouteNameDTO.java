package com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RouteNameDTO {

    @JsonProperty("geocode_name")
    private String geocodeName;

    @JsonProperty("location_type")
    private String locationType;

    @JsonProperty("stoppage_order")
    private Integer stoppageOrder;

}
