package com.github.automation_engine.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.automation_engine.rule.RuleEvaluator;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaEventConsumer {
    private final ObjectMapper objectMapper;
    private final RuleEvaluator ruleEvaluator;

    public KafkaEventConsumer(RuleEvaluator ruleEvaluator) {
        this.objectMapper = new ObjectMapper();
        this.objectMapper.findAndRegisterModules();
        this.ruleEvaluator = ruleEvaluator;
    }

    @KafkaListener(topics = "events-topic", groupId = "automation-engine-group")
    public void consume(String message) {
        try {
            Event event = objectMapper.readValue(message, Event.class);
            System.out.printf("Consumed event from Kafka: %s at %s\n", event.getType(), event.getOccurredAt());
            ruleEvaluator.evaluate(event);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
