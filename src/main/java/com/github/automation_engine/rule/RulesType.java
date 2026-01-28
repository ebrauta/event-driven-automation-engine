package com.github.automation_engine.rule;

import lombok.Getter;

@Getter
public enum RulesType {
    USER_REGISTERED("USER_REGISTERED", "Send welcome email");

    private final String type;
    private final String description;

    RulesType(String type, String description) {
        this.type = type;
        this.description = description;
    }
}
