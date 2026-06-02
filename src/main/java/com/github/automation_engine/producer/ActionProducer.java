package com.github.automation_engine.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.automation_engine.infra.config.ActionQueueConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ActionProducer {
    private static final Logger logger = LoggerFactory.getLogger(ActionProducer.class);
    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public ActionProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public void sendAction(Object actionMessage) {
        try {
            String json = objectMapper.writeValueAsString(actionMessage);
            rabbitTemplate.convertAndSend(ActionQueueConfig.QUEUE_NAME, json);
            logger.info("Action sent to RabbitMQ: {}", json);
        } catch (JsonProcessingException e) {
            logger.error(e.getMessage());
            throw new RuntimeException("Failed to send action to RabbitMQ", e);
        }
    }
}
