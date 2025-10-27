package com.technonext.centralizedwebsocketserver.model.dto.response.tripTracking;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FinalFareResponseDTO {
    @JsonProperty("collection_amount")
    private Double collectionAmount;

    @JsonProperty("applied_promo_camp_id")
    private String appliedPromoCampId;

    @JsonProperty("applied_promo_code")
    private String appliedPromoCode;

    @JsonProperty("driver")
    private Driver driver;

    @JsonProperty("user")
    private User user;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Driver {
        @JsonProperty("collection")
        private Section collection;

        @JsonProperty("earnings")
        private Section earnings;

        @JsonProperty("final_calculation")
        private Section finalCalculation;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class User {
        @JsonProperty("fare_breakdown")
        private Section fareBreakdown;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Section {
        @JsonProperty("title")
        private String title;

        @JsonProperty("final_pay")
        private Item finalPay;

        @JsonProperty("items")
        private List<Item> items;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Item {
        @JsonProperty("label")
        private String label;

        @JsonProperty("amount")
        private BigDecimal amount;
    }
}
