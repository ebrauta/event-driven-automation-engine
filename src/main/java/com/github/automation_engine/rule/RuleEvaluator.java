package com.github.automation_engine.rule;

import com.github.automation_engine.infra.database.RedisService;
import com.github.automation_engine.event.Event;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.Duration;
import java.util.Base64;
import java.util.List;

@Service
public class RuleEvaluator {
    private final List<IRule> rules;
    private final RedisService redisService;

    public RuleEvaluator(List<IRule> rules, RedisService redisService) {
        this.rules = rules;
        this.redisService = redisService;
    }

    public void evaluate(Event event) {
        try {
            String eventKey = generateKey(event);
            if (redisService.isProcessed(eventKey)) {
                System.out.println("Event already processed, skipping: " + event.getId());
                return;
            }
            rules.stream().filter(r -> r.matches(event)).forEach(r -> r.execute(event));
            redisService.markProcessed(eventKey, Duration.ofHours(24));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String generateKey(Event event) throws Exception{
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        String payloadString = event.getPayload().toString();
        byte[] hash = digest.digest(payloadString.getBytes(StandardCharsets.UTF_8));
        String hashBase64 = Base64.getEncoder().encodeToString(hash);
        return event.getType() +  ":" + hashBase64;
    }
}
