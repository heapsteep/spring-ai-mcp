package com.heapsteep.travel.controller;

import com.heapsteep.travel.dto.ChatRequest;
import com.heapsteep.travel.dto.ChatResponse;
import com.heapsteep.travel.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(@RequestBody ChatRequest request) {
        String result = chatService.handleMessage(request.getMessage());
        return new ChatResponse(result);
    }
}
