package com.stackunderflow.model;

import java.util.List;

public record Question(
    String id,
    String category,
    String question,
    List<String> choices,
    int correctIndex,
    String explanation
) {}
