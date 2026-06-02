package com.github.automation_engine.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.automation_engine.action.ActionType;
import com.github.automation_engine.action.IAction;
import com.github.automation_engine.infra.config.ActionQueueConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ActionConsumer {
    private static final Logger logger = LoggerFactory.getLogger(ActionConsumer.class);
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
            logger.error(e.getMessage());
        }
    }
}
