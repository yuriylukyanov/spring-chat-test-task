package com.example.postgres.demo.controllers;

import com.example.postgres.demo.dto.MessageDTO;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.postgres.demo.dto.AddMessage;
import com.example.postgres.demo.dto.MessagesEntryCount;
import com.example.postgres.demo.dto.MessagesGet;
import com.example.postgres.demo.services.MessageService;

import java.util.List;

@RestController
@RequestMapping("messages")
@SecurityRequirement(name = "bearer-token")
@Tag(name = "Message operations")
public class MessageController {
    private MessageService messageService;

    public MessageController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping(value = "add")
    public void addMessage(@RequestBody AddMessage dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        messageService.createMessage(dto, user);
    }

    @PostMapping(value = "get")
    public ResponseEntity<List<MessageDTO>> getMessage(@RequestBody MessagesGet dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        return ResponseEntity.ok(messageService.getMessages(dto, user));
    }

    @PostMapping(value = "entry/count")
    public ResponseEntity<Integer> entryCount(@RequestBody MessagesEntryCount dto) throws Exception {
        var user = ControllerUtils.getCurrentUser();
        return ResponseEntity.ok(messageService.getEntryCount(dto, user));
    }
}
