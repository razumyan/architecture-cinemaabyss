package com.example.cinemaabyss.events;

import lombok.RequiredArgsConstructor;
import org.apache.kafka.clients.admin.AdminClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;
import java.util.concurrent.TimeUnit;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventsController {

    private final AdminClient adminClient;

    @GetMapping("health")
    protected Map<String, Boolean> doHealthCheck() {
        try {
            var describeClusterResult = adminClient.describeCluster();
            describeClusterResult.clusterId().get(10, TimeUnit.SECONDS);
            return Map.of("status", true);
        } catch (Exception e) {
            return Map.of("status", false);
        }
    }
}
