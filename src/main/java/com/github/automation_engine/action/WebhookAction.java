package com.github.automation_engine.action;

import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.Map;

public class WebhookAction implements IAction {

    private final WebClient webClient;
    private final String url;
    private final Map<String, Object> payload;

    public WebhookAction(WebClient webClient, String url, Map<String, Object> payload) {
        this.webClient = webClient;
        this.url = url;
        this.payload = payload;
    }

    @Override
    public void execute() {
        try {
            webClient.post()
                    .uri(url)
                    .bodyValue(payload)
                    .retrieve()
                    .toBodilessEntity()
                    .timeout(Duration.ofSeconds(5))
                    .block();
            System.out.println("Webhook sent to " + url);
        } catch (Exception e){
            System.err.println("Webhook failed: " + e.getMessage());
        }
    }
}
