package org.example.springaiagentdemo.controller;

import org.example.springaiagentdemo.dto.ChatRequest;
import org.example.springaiagentdemo.dto.ChatResponse;
import org.example.springaiagentdemo.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {

        String result = chatService.chat(request.message());

        return new ChatResponse(result);
    }

}