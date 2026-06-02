package com.github.automation_engine.action;

import com.github.automation_engine.infra.services.WebHookService;

import java.util.Map;

public class WebhookAction implements IAction {

    private final WebHookService webHookService;
    private final String url;
    private final Map<String, Object> payload;

    public WebhookAction(WebHookService webHookService, String url, Map<String, Object> payload) {
        this.url = url;
        this.payload = payload;
        this.webHookService = webHookService;
    }

    @Override
    public void execute() {
        webHookService.send(url, payload);
    }
}
