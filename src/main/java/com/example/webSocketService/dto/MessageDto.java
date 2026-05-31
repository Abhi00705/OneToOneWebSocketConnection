package com.example.webSocketService.dto;


import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MessageDto {
    String sender;
    String reciver;
    String message;
}
