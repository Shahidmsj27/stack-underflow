package com.stackunderflow.service;

import com.stackunderflow.model.*;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;

@Service
public class CardGeneratorService {

    private final RestClient restClient;
    private final String model;
    private final CardContentService cardContentService;
    private final ObjectMapper mapper = new ObjectMapper();

    public CardGeneratorService(@Value("${ai.api.url}") String apiUrl,
                                @Value("${ai.model}") String model,
                                CardContentService cardContentService) {
        this.model = model;
        this.cardContentService = cardContentService;
        this.restClient = RestClient.builder()
                .baseUrl(apiUrl)
                .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .build();
    }

    public CardContent generate(String apiKey, String category) {
        String prompt = """
                Generate a random computer science concept card for the category "%s".
                Return ONLY a raw JSON object with these exact fields (no markdown, no code blocks, no backticks):
                {"topic": "Short topic name", "title": "Catchy one-line title", "summary": "One sentence", "detail": "2-3 sentence deep dive", "emoji": "single relevant emoji"}
                Make sure the card is different from common concepts. Be creative but accurate.""".formatted(category);

        var messages = List.of(
                new ChatRequest.Message("system", "You generate concise CS education cards. Return only raw JSON."),
                new ChatRequest.Message("user", prompt)
        );
        var request = new ChatRequest(model, messages, 500, 0.9);

        try {
            var response = restClient.post()
                    .header("Authorization", "Bearer " + apiKey)
                    .body(request)
                    .retrieve()
                    .body(ChatResponse.class);

            if (response != null && response.choices() != null && !response.choices().isEmpty()) {
                String content = response.choices().get(0).message().content();
                JsonNode json = mapper.readTree(content);
                String id = "gen_" + System.currentTimeMillis();
                Card card = new Card(id,
                        json.get("topic").asText(),
                        json.get("title").asText(),
                        json.get("summary").asText(),
                        json.get("detail").asText(),
                        category,
                        json.get("emoji").asText(),
                        false);
                return cardContentService.saveGenerated(card);
            }
        } catch (Exception e) {
            return fallbackCard(category);
        }
        return fallbackCard(category);
    }

    private CardContent fallbackCard(String category) {
        String id = "gen_" + System.currentTimeMillis();
        Card card = new Card(id, "Try Again", "Generation failed",
                "Could not generate a card right now.",
                "Check your API key or try again later.", category, "\uD83D\uDCA1", false);
        return cardContentService.saveGenerated(card);
    }
}
