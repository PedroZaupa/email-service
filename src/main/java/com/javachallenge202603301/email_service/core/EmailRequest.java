package com.javachallenge202603301.email_service.core;

public record EmailRequest(String to, String subject, String body) {
}
