package com.github.automation_engine.event;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;

@Getter
public class Event {

    private UUID id;
    private String type;
    private Map<String, Object> payload;
    private Instant occurredAt;

    public Event(String type, Map<String, Object> payload) {
        this.id = UUID.randomUUID();
        this.type = type;
        this.payload = payload;
        this.occurredAt = Instant.now();
    }

    @JsonCreator
    public Event(
            @JsonProperty("id") UUID id,
            @JsonProperty("type") String type,
            @JsonProperty("payload") Map<String, Object> payload,
            @JsonProperty("occurredAt") Instant occurredAt
    ) {
        this.id = id != null ? id : UUID.randomUUID();
        this.type = type;
        this.payload = payload;
        this.occurredAt = occurredAt != null ? occurredAt : Instant.now();
    }
}
