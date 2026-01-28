package com.github.automation_engine.action;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ActionConsumer {

    private final ObjectMapper objectMapper;

    public ActionConsumer() {
        this.objectMapper = new ObjectMapper();
    }

    @RabbitListener(queues = ActionQueueConfig.QUEUE_NAME)
    public void consume(String messageStr) {
        try {
            Map<String, Object> message = objectMapper.readValue(messageStr, Map.class);
            ActionType type = ActionType.valueOf((String) message.get("type"));
            IAction action = type.create(message);
            action.execute();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
