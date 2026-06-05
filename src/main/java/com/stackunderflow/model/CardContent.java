package com.stackunderflow.model;

public record CardContent(
    String id,
    String topic,
    String title,
    String summary,
    String detail,
    String category,
    String emoji
) {}
