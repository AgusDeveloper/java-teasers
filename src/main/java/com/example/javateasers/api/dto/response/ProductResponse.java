package com.example.javateasers.api.dto.response;

import java.time.OffsetDateTime;

public record ProductResponse(long id, OffsetDateTime createdAt, String name) {
}
