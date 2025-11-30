package com.technonext.centralizedwebsocketserver.model.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class TestMessageRequest {
    private Integer listNo;
    private String message;
}