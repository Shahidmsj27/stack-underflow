package com.stackunderflow.model;

import java.util.List;

public record ChatRequest(
    String model,
    List<Message> messages,
    int maxTokens,
    double temperature
) {
    public record Message(String role, String content) {}
}
