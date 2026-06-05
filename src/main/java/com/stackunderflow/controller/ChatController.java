package com.stackunderflow.controller;

import com.stackunderflow.service.ChatService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class ChatController {

    private static final String SYSTEM_PROMPT = """
            You are a concise CS tutor. Answer in 2-4 short sentences. \
            No greetings, no disclaimers, no markdown. Jump straight to the answer.""";

    private final ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/chat")
    public Map<String, String> chat(@RequestBody ChatInput body) {
        String context = "Topic: " + body.topic + "\n\n" + body.context;
        String reply = chatService.chat(body.apiKey, SYSTEM_PROMPT, context, body.message);
        return Map.of("reply", reply);
    }

    public record ChatInput(String apiKey, String topic, String context, String message) {}
}
