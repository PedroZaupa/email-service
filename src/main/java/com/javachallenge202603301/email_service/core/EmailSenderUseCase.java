package com.javachallenge202603301.email_service.core;

public interface EmailSenderUseCase {

    void sendEmail(String to, String subject, String body);
}
