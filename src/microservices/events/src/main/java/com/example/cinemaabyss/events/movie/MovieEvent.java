package com.example.cinemaabyss.events.movie;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Value;

@Value
public class MovieEvent {
    @JsonProperty("movie_id")
    Long movieId;

    String action;

    String title;

    @JsonProperty("user_id")
    Long userId;
}
