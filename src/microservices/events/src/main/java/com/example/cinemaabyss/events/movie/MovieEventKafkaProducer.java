package com.example.cinemaabyss.events.movie;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
class MovieEventKafkaProducer {

    private final KafkaTemplate<Long, MovieEvent> kafkaTemplate;

    public SendResult<Long, MovieEvent> sendMovie(MovieEvent event) {
        return kafkaTemplate.send(MovieEventUtils.TOPIC, event.getMovieId(), event).join();
    }
}
