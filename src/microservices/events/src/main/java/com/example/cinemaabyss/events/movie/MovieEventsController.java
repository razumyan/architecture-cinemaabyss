package com.example.cinemaabyss.events.movie;

import com.example.cinemaabyss.events.EventSendingFailedException;
import com.example.cinemaabyss.events.SentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/events/movie")
@RequiredArgsConstructor
public class MovieEventsController {

    private final MovieEventKafkaProducer movieEventKafkaProducer;

    @PostMapping(consumes = MimeTypeUtils.APPLICATION_JSON_VALUE)
    @ResponseStatus(code = HttpStatus.CREATED)
    public SentStatus send(@RequestBody MovieEvent event) {
        try {
            log.info("Sending movie event: {}", event);
            movieEventKafkaProducer.sendMovie(event);
            return SentStatus.SUCCESS;
        } catch (Exception e) {
            log.error("Failed to send movie event: {}", event, e);
            throw new EventSendingFailedException(e);
        }
    }
}
