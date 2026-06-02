package com.github.automation_engine.infra.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.Map;

@Service
public class WebHookService {
    private static final Logger logger = LoggerFactory.getLogger(WebHookService.class);
    private final WebClient webClient;

    public WebHookService(WebClient webClient) {
        this.webClient = webClient;
    }

    public void send(
            String url,
            Map<String, Object> payload
    ) {
        try {
            webClient.post()
                    .uri(url)
                    .bodyValue(payload)
                    .retrieve()
                    .toBodilessEntity()
                    .timeout(Duration.ofSeconds(5))
                    .block();
            logger.info("Webhook sent to {}", url);
        } catch (Exception e) {
            logger.error("Webhook failed: {}", e.getMessage());
        }
    }
}
