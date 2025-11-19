package com.technonext.centralizedwebsocketserver.model.dto.response.ping;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PingTestResponse {
    private String username;
    private String message;
    private Long serverTimestamp;
    private String status;
}
