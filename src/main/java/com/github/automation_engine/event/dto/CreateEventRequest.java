package com.github.automation_engine.event.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;

import java.util.Map;

@Getter
public class CreateEventRequest {
    @NotBlank
    private String type;

    @NotNull
    private Map<String, Object> payload;

}
