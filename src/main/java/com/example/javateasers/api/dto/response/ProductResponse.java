package com.example.javateasers.api.dto.response;

import java.time.OffsetDateTime;

public class ProductResponse {

    private final long id;
    private final OffsetDateTime createdAt;
    private final String name;

    public ProductResponse(long id, OffsetDateTime createdAt, String name) {
        this.id = id;
        this.createdAt = createdAt;
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public OffsetDateTime getCreatedAt() {
        return createdAt;
    }

    public String getName() {
        return name;
    }
}
