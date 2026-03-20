package com.example.cinemaabyss.events.user;

import com.example.cinemaabyss.events.EventsUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
class UserEventKafkaConsumer {

    @KafkaListener(
            topics = UserEventUtils.TOPIC,
            groupId = EventsUtils.CINEMAABYSS_GROUP_ID,
            containerFactory = EventsUtils.LISTENER_CONTAINER_FACTORY
    )
    public void consumeUser(@Payload UserEvent userEvent) {
        log.info("Received user event: {}", userEvent);
    }
}
