package com.example.webSocketService.dto;

import jdk.jfr.Timestamp;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ChatResponseDto {
    String name;
    String message;
    String timestamp;
}
