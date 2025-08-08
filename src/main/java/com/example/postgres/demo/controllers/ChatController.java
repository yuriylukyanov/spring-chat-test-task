package com.example.postgres.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.postgres.demo.dto.AddChat;
import com.example.postgres.demo.services.ChatService;

@RestController
@RequestMapping("chats")
public class ChatController {
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping(value = "add")
    public ResponseEntity createChat(@RequestBody AddChat dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        return ResponseEntity.ok(chatService.createChat(dto, user));
    }

    @PostMapping(value = "get")
    public ResponseEntity getChats() throws Exception {
        var user = ControllerUtils.getCurrentUser();
        var chats = chatService.getChats(user);
        return ResponseEntity.ok(chats);
    }
}
