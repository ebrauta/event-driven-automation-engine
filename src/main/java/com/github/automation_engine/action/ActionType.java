package com.github.automation_engine.action;

import com.github.automation_engine.infra.core.SpringContext;
import com.github.automation_engine.infra.services.EmailService;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

public enum ActionType {
    SEND_EMAIL {
        @Override
        public IAction create(Map<String, Object> payload) {
            return new SendEmailAction(
                    SpringContext.getBean(EmailService.class),
                    (String) payload.get("email"),
                    (String) payload.get("subject"),
                    (String) payload.get("body")
            );
        }
    },
    LOG {
        @Override
        public IAction create(Map<String, Object> payload) {
            return () -> System.out.println("Log action: " + payload);
        }
    },
    WEBHOOK {
        @Override
        public IAction create(Map<String, Object> payload) {
            return new WebhookAction(
                    SpringContext.getBean(WebClient.class),
                    (String) payload.get("url"),
                    payload
            );
        }
    };

    public abstract IAction create(Map<String, Object> payload);
}
