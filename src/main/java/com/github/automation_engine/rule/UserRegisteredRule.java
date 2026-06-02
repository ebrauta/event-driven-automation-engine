package com.github.automation_engine.rule;

import com.github.automation_engine.producer.ActionProducer;
import com.github.automation_engine.action.ActionType;
import com.github.automation_engine.event.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserRegisteredRule implements IRule {
    private static final Logger logger = LoggerFactory.getLogger(UserRegisteredRule.class);
    @Value("${WEBHOOK_URL}")
    private String webHookURL;

    private final ActionProducer actionProducer;

    public UserRegisteredRule(ActionProducer actionProducer) {
        this.actionProducer = actionProducer;
    }

    @Override
    public boolean matches(Event event) {
        return RulesType.USER_REGISTERED.getType().equals(event.getType());
    }

    @Override
    public void execute(Event event) {
        String email = (String) event.getPayload().get("email");
        Map<String, Object> actionMailMessage = Map.of(
                "type", ActionType.SEND_EMAIL.name(),
                "email", email,
                "subject", "Welcome!",
                "body","""
                        <h2>Welcome</h2>
                        <p>Thank you for registering, <strong>%s</strong></p>
                        <p>Your automation journey starts now</p>
                        """.formatted(email)
        );
        actionProducer.sendAction(actionMailMessage);
        Map<String, Object> actionWebHookMessage = Map.of(
                "type", ActionType.WEBHOOK.name(),
                "url",webHookURL,
                "event", event.getType(),
                "payload", event.getPayload()
        );
        actionProducer.sendAction(actionWebHookMessage);
        logger.info("Rule matched ({})\n", RulesType.USER_REGISTERED.getType());
    }
}
