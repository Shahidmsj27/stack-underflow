package com.stackunderflow.service;

import com.stackunderflow.model.ChatRequest;
import com.stackunderflow.model.ChatResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class ChatService {

    private final RestClient restClient;
    private final String model;

    public ChatService(@Value("${ai.api.url}") String apiUrl,
                       @Value("${ai.model}") String model) {
        this.model = model;
        this.restClient = RestClient.builder()
                .baseUrl(apiUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public String chat(String apiKey, String systemPrompt, String context, String userMessage) {
        var messages = List.of(
                new ChatRequest.Message("system", systemPrompt),
                new ChatRequest.Message("assistant", context),
                new ChatRequest.Message("user", userMessage)
        );
        var request = new ChatRequest(model, messages, 300, 0.5);

        var response = restClient.post()
                .header("Authorization", "Bearer " + apiKey)
                .body(request)
                .retrieve()
                .body(ChatResponse.class);

        if (response != null && response.choices() != null && !response.choices().isEmpty()) {
            return response.choices().get(0).message().content();
        }
        return "I couldn't generate a response right now.";
    }
}
