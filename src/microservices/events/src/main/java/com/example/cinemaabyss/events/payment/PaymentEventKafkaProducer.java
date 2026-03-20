package com.example.cinemaabyss.events.payment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
class PaymentEventKafkaProducer {

    private final KafkaTemplate<Long, PaymentEvent> kafkaTemplate;

    public SendResult<Long, PaymentEvent> sendPayment(PaymentEvent event) {
        return kafkaTemplate.send(PaymentEventUtils.TOPIC, event.getPaymentId(), event).join();
    }
}
