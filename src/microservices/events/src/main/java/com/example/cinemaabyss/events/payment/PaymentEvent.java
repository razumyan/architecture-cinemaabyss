package com.example.cinemaabyss.events.payment;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.math.BigDecimal;
import java.time.Instant;

@Value
class PaymentEvent {
    @JsonProperty("payment_id")
    Long paymentId;

    @JsonProperty("user_id")
    Long userId;

    BigDecimal amount;

    String status;

    Instant timestamp;

    @JsonProperty("method_type")
    String method;
}
