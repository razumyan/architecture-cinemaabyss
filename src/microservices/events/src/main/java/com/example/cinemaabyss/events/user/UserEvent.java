package com.example.cinemaabyss.events.user;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

import java.time.Instant;

@Value
class UserEvent {
    @JsonProperty("user_id")
    Long userId;

    Instant timestamp;

    String action;

    String username;
}
