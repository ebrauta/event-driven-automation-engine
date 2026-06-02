package com.github.automation_engine.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.automation_engine.event.Event;
import com.github.automation_engine.rule.RuleEvaluator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaEventConsumer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaEventConsumer.class);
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
            logger.info("Consumed event from Kafka: {} at {}\n", event.getType(), event.getOccurredAt());
            ruleEvaluator.evaluate(event);
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }
}
