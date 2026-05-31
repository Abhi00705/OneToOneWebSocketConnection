package com.example.webSocketService.controller;
import com.example.webSocketService.dto.MessageDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jmx.export.annotation.ManagedAttribute;
import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {
    @Autowired
    private SimpMessagingTemplate simpMessagingTemplate;

    @MessageMapping("/private-message")
    public void oneToOneChat( MessageDto messageDto){
        simpMessagingTemplate.convertAndSend("/topic/private/"+messageDto.getReciver(), messageDto);
    }
}
