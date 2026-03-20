package com.example.cinemaabyss.events;

import lombok.Builder;
import lombok.Value;
import lombok.extern.jackson.Jacksonized;

@Value
@Builder
@Jacksonized
public class SentStatus {

    public static final SentStatus SUCCESS = SentStatus.builder()
            .status("success")
            .build();

    public static final SentStatus FAILED = SentStatus.builder()
            .status("failed")
            .build();

    String status;
}
