package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.ChatDTO;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.postgres.demo.dto.AddChat;
import com.example.postgres.demo.services.ChatService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("chats")
@SecurityRequirement(name = "bearer-token")
@Tag(name = "Chat operations")
public class ChatController {
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping(value = "add")
    public ResponseEntity<UUID> createChat(@RequestBody AddChat dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        return ResponseEntity.ok(chatService.createChat(dto, user));
    }

    @PostMapping(value = "get")
    public ResponseEntity<List<ChatDTO>> getChats() {
        var user = ControllerUtils.getCurrentUser();
        var chats = chatService.getChats(user);
        return ResponseEntity.ok(chats);
    }
}
