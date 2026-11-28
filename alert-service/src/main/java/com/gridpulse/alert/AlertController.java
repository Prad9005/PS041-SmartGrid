package com.gridpulse.alert;

import org.springframework.web.bind.annotation.*;
import java.time.Instant;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

@RestController
@RequestMapping("/api/alerts")
public class AlertController {
    private final List<Alert> alerts = new CopyOnWriteArrayList<>();

    @PostMapping("/check")
    public Alert check(@RequestBody CheckRequest r) {
        boolean exceeded = r.consumptionKwh() > r.thresholdKwh();
        Alert a = new Alert(UUID.randomUUID().toString(), r.meterId(), r.consumptionKwh(), r.thresholdKwh(),
                exceeded ? "HIGH_CONSUMPTION" : "NORMAL",
                exceeded ? "Consumption threshold exceeded" : "Consumption within limit", Instant.now());
        if (exceeded)
            alerts.add(a);
        return a;
    }

    @GetMapping
    public List<Alert> all() {
        return alerts;
    }

    public record CheckRequest(String meterId, double consumptionKwh, double thresholdKwh) {
    }

    public record Alert(String id, String meterId, double consumptionKwh, double thresholdKwh, String severity,
            String message, Instant createdAt) {
    }
}
