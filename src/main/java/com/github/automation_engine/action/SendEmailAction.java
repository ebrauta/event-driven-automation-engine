package com.github.automation_engine.action;

import com.github.automation_engine.infra.services.EmailService;

public class SendEmailAction implements IAction {

    private final String email;
    private final String subject;
    private final String body;
    private final EmailService emailService;

    public SendEmailAction(EmailService emailService, String email, String subject, String body) {
        this.email = email;
        this.subject = subject;
        this.body = body;
        this.emailService = emailService;
    }

    @Override
    public void execute() {
        emailService.send(email, subject, body);
    }
}
