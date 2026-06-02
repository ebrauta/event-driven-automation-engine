package com.github.automation_engine.infra.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ActionQueueConfig {
    public static final String QUEUE_NAME = "actions-queue";

    @Bean
    public Queue actionQueue() {
        return new Queue(QUEUE_NAME, true);
    }
}
