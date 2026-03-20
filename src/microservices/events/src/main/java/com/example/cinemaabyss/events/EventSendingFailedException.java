package com.example.cinemaabyss.events;

public class EventSendingFailedException extends RuntimeException {
    public EventSendingFailedException(Throwable cause) {
        super(cause);
    }
}
