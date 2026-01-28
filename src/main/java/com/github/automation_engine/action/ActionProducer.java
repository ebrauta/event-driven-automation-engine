package com.github.automation_engine.action;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class ActionProducer {

    private final RabbitTemplate rabbitTemplate;
    private final ObjectMapper objectMapper;

    public ActionProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
        this.objectMapper = new ObjectMapper();
    }

    public void sendAction(Object actionMessage) {
        try{
            String json = objectMapper.writeValueAsString(actionMessage);
            rabbitTemplate.convertAndSend(ActionQueueConfig.QUEUE_NAME, json);
            System.out.println("Action sent to RabbitMQ: " + json);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Failed to send action to RabbitMQ", e);
        }
    }
}
