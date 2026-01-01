package com.technonext.centralizedwebsocketserver.testing;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TestMessage {
    private String recipient;      // who receives it
    private String messageType;    // e.g., "BID", "SESSION", "CUSTOM"
    private String content;        // simple text
    private Map<String, Object> data;  // any additional data
}