package com.github.automation_engine.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.github.automation_engine.event.Event;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;


@Service
public class KafkaEventProducer {
    private static final Logger logger = LoggerFactory.getLogger(KafkaEventProducer.class);
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KafkaEventProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void sendEvent(Event event) {
        try {
            String payload = objectMapper.writeValueAsString(event);
            kafkaTemplate.send("events-topic", event.getId().toString(), payload);
            logger.info("Published event to Kafka: {}", event.getType());
        } catch (JsonProcessingException e) {
            logger.error(e.getMessage());
            throw new RuntimeException("Failed to send action to Kafka", e);
        }
    }
}
