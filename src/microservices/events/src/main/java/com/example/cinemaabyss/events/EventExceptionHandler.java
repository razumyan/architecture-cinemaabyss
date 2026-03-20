package com.example.cinemaabyss.events;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class EventExceptionHandler {

    @ExceptionHandler(EventSendingFailedException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    public SentStatus handleSendingEventFailure() {
        return SentStatus.FAILED;
    }
}
