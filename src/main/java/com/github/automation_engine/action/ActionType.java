package com.github.automation_engine.action;

import com.github.automation_engine.infra.core.SpringContext;
import com.github.automation_engine.infra.services.EmailService;
import com.github.automation_engine.infra.services.WebHookService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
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
            return () -> logger.info("Log action: {}", payload);
        }
    },
    WEBHOOK {
        @Override
        public IAction create(Map<String, Object> payload) {
            return new WebhookAction(
                    SpringContext.getBean(WebHookService.class),
                    (String) payload.get("url"),
                    payload
            );
        }
    };
    private static final Logger logger = LoggerFactory.getLogger(ActionType.class);
    public abstract IAction create(Map<String, Object> payload);
}
