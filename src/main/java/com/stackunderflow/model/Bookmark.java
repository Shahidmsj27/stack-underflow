package com.stackunderflow.model;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "bookmarks",
       uniqueConstraints = @UniqueConstraint(columnNames = {"cardId", "deviceUuid"}))
public class Bookmark {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String cardId;
    private String deviceUuid;
    private Instant createdAt;

    public Bookmark() {}

    public Bookmark(String cardId, String deviceUuid) {
        this.cardId = cardId;
        this.deviceUuid = deviceUuid;
        this.createdAt = Instant.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getCardId() { return cardId; }
    public void setCardId(String cardId) { this.cardId = cardId; }
    public String getDeviceUuid() { return deviceUuid; }
    public void setDeviceUuid(String deviceUuid) { this.deviceUuid = deviceUuid; }
    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
