package com.example.cinemaabyss.events.movie;

import com.example.cinemaabyss.events.EventsUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
class MovieEventKafkaConsumer {

    @KafkaListener(
            topics = MovieEventUtils.TOPIC,
            groupId = EventsUtils.CINEMAABYSS_GROUP_ID,
            containerFactory = EventsUtils.LISTENER_CONTAINER_FACTORY
    )
    public void consumePayment(@Payload MovieEvent movieEvent) {
        log.info("Received movie event: {}", movieEvent);
    }
}
