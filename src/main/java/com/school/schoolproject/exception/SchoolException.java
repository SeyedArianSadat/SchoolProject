package com.school.schoolproject.exception;

import lombok.Getter;

@Getter
public class SchoolException extends Exception {
    private final String userMessage;
    private final String logMessage;

    public SchoolException(String userMessage, String logMessage) {
        super(logMessage);
        this.userMessage = userMessage;
        this.logMessage = logMessage;
    }
    public SchoolException(String message) {
        this(message, message);
    }
}
