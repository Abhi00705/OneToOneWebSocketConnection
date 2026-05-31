package com.example.webSocketService.controller;

import com.example.webSocketService.dto.*;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Controller;

@Controller
public class TestController {
    public final SimpMessagingTemplate simpMessagingTemplate;
    public TestController(SimpMessagingTemplate simpMessagingTemplate){
        this.simpMessagingTemplate=simpMessagingTemplate;
    }

    @MessageMapping("/ping")
    @SendTo("/topic/ping")
    public TestResponseDto pingCheck(TestRequestDto message){
        System.out.println(message.getData());
        return TestResponseDto.builder().data("recived").build();
    }

//    @Scheduled(fixedDelay = 2000)
//    public void sendPeriodicMessage(){
//        System.out.println("message execute");
//        simpMessagingTemplate.convertAndSend("/topic/schedule", "Periodic Message: "+System.currentTimeMillis());
//    }

    @MessageMapping("/chat")
    @SendTo("/topic/message")
    public ChatResponseDto chating(ChatRequestDto chatRequestDto){
        return ChatResponseDto.builder()
                .name(chatRequestDto.getName())
                .message(chatRequestDto.getMessage())
                .timestamp(""+System.currentTimeMillis())
                .build();
    }



}



