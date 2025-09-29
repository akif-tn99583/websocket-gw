package com.technonext.centralizedwebsocketserver.controller;

import com.technonext.centralizedwebsocketserver.service.WebSocketService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
public class TestController {
    private final WebSocketService webSocketService;
    @PostMapping("{userId}")
    public void something(@PathVariable String userId){
        System.out.println("found rest request");
        webSocketService.sendToUser(userId,"/queue/bid","");
    }

}
