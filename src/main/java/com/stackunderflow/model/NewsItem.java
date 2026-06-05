package com.stackunderflow.model;

public record NewsItem(
    String title,
    String link,
    String summary,
    String source,
    String publishedDate
) {}