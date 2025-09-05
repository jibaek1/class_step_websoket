package com.example.class_step_websocket.chat;

enum MessageType {
    CHAT, SYSTEM, ERROR,INFO
}

public class ChatMessageDto {
    private Integer id;
    private String content;
    private String sender;
    private MessageType messageType;

    // 문자열로 만들어진 값들을 DTO로 받아서 JSON형식으로 응답하기
}

