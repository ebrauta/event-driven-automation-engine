package com.github.automation_engine.rule;

import com.github.automation_engine.action.ActionProducer;
import com.github.automation_engine.action.ActionType;
import com.github.automation_engine.event.Event;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class UserRegisteredRule implements IRule {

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
                "url","https://webhook.site/b9c4bfe9-8abc-4927-909f-b4cdd7734041",
                "event", event.getType(),
                "payload", event.getPayload()
        );
        actionProducer.sendAction(actionWebHookMessage);
        System.out.printf("Rule matched (%s)\n", RulesType.USER_REGISTERED.getType());
    }
}
