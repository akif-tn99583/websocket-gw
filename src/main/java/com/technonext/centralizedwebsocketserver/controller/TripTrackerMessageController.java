package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.model.dto.request.tripTracker.TripDirectionChangeRequest;
import com.technonext.centralizedwebsocketserver.service.socketSendingService.WebSocketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
@Slf4j
public class TripTrackerMessageController {

    private final WebSocketService webSocketService;

    @MessageMapping("/trip/change-direction")
    public void handleTripDirection(@Payload TripDirectionChangeRequest tripDirectionChangeRequest) {
        log.info("Trip Direction Change Request " + tripDirectionChangeRequest);
        webSocketService.sendToTopic("/topic/trip." + tripDirectionChangeRequest.getTripId() + ".status",
                tripDirectionChangeRequest);
        log.info("Trip Direction Change Request sent to topic " + tripDirectionChangeRequest);
    }
}
