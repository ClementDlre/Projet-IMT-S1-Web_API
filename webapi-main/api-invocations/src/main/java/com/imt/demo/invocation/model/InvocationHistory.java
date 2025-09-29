package com.imt.demo.invocation.model;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.MongoId;

import java.util.UUID;
import java.time.LocalDateTime;

@Document
public class InvocationHistory {
    @MongoId
    private UUID id;

    private UUID playerId;
    private int invocationId;
    private LocalDateTime createdAt;
    private Status status;

    // Constructor
    public InvocationHistory(UUID playerId, int invocationId, LocalDateTime createdAt, Status status) {
        this.id = UUID.randomUUID();
        this.playerId = playerId;
        this.invocationId = invocationId;
        this.createdAt = createdAt;
        this.status = status;
    }

    public UUID getId() {
        return id;
    }

    public UUID getPlayerId() {
        return playerId;
    }

    public void setPlayerId(UUID playerId) {
        this.playerId = playerId;
    }

    public int getInvocationId() {
        return invocationId;
    }

    public void setInvocationId(int invocationId) {
        this.invocationId = invocationId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "InvocationHistory{" +
                "id=" + id +
                "playerId=" + playerId +
                ", invocationId=" + invocationId +
                ", createdAt=" + createdAt +
                ", status=" + status +
                '}';
    }
}
