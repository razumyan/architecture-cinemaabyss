package com.example.cinemaabyss.events.user;

import com.example.cinemaabyss.events.EventSendingFailedException;
import com.example.cinemaabyss.events.SentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events/user")
@RequiredArgsConstructor
@Slf4j
class UserEventsController {

    private final UserEventKafkaProducer userEventKafkaProducer;

    @PostMapping(consumes = MimeTypeUtils.APPLICATION_JSON_VALUE)
    @ResponseStatus(code = HttpStatus.CREATED)
    public SentStatus send(@RequestBody UserEvent event) {
        try {
            log.info("Sending user event: {}", event);
            userEventKafkaProducer.sendUser(event);
            return SentStatus.SUCCESS;
        } catch (Exception e) {
            log.error("Failed to send user event: {}", event, e);
            throw new EventSendingFailedException(e);
        }
    }
}
