package com.example.cinemaabyss.events.payment;

import com.example.cinemaabyss.events.EventSendingFailedException;
import com.example.cinemaabyss.events.SentStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.util.MimeTypeUtils;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/events/payment")
@RequiredArgsConstructor
class PaymentEventsController {

    private final PaymentEventKafkaProducer paymentEventKafkaProducer;

    @PostMapping(consumes = MimeTypeUtils.APPLICATION_JSON_VALUE)
    @ResponseStatus(code = HttpStatus.CREATED)
    public SentStatus send(@RequestBody PaymentEvent event) {
        try {
            log.info("Sending payment event: {}", event);
            paymentEventKafkaProducer.sendPayment(event);
            return SentStatus.SUCCESS;
        } catch (Exception e) {
            log.error("Failed to send payment event: {}", event, e);
            throw new EventSendingFailedException(e);
        }
    }
}
