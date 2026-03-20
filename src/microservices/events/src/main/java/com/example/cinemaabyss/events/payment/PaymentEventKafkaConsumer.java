package com.example.cinemaabyss.events.payment;

import com.example.cinemaabyss.events.EventsUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Slf4j
@Service
class PaymentEventKafkaConsumer {

    @KafkaListener(
            topics = PaymentEventUtils.TOPIC,
            groupId = EventsUtils.CINEMAABYSS_GROUP_ID,
            containerFactory = EventsUtils.LISTENER_CONTAINER_FACTORY
    )
    public void consumePayment(@Payload PaymentEvent paymentEvent) {
        log.info("Received payment event: {}", paymentEvent);
    }
}
