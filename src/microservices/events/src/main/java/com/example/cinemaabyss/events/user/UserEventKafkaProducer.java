package com.example.cinemaabyss.events.user;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
class UserEventKafkaProducer {

    private final KafkaTemplate<Long, UserEvent> kafkaTemplate;

    public SendResult<Long, UserEvent> sendUser(UserEvent event) {
        return kafkaTemplate.send(UserEventUtils.TOPIC, event.getUserId(), event).join();
    }
}
