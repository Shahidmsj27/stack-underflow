package com.stackunderflow.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "cards")
public class Card {

    @Id
    private String id;
    private String topic;
    private String title;
    @Column(length = 500)
    private String summary;
    @Column(columnDefinition = "TEXT")
    private String detail;
    private String category;
    private String emoji;
    private boolean seeded;
    private Instant createdAt;

    public Card() {}

    public Card(String id, String topic, String title, String summary, String detail, String category, String emoji, boolean seeded) {
        this.id = id;
        this.topic = topic;
        this.title = title;
        this.summary = summary;
        this.detail = detail;
        this.category = category;
        this.emoji = emoji;
        this.seeded = seeded;
        this.createdAt = Instant.now();
    }

    public CardContent toContent() {
        return new CardContent(id, topic, title, summary, detail, category, emoji);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTopic() { return topic; }
    public void setTopic(String topic) { this.topic = topic; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public String getEmoji() { return emoji; }
    public void setEmoji(String emoji) { this.emoji = emoji; }
    public boolean isSeeded() { return seeded; }
    public void setSeeded(boolean seeded) { this.seeded = seeded; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
