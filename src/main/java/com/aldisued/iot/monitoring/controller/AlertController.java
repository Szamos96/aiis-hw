package com.aldisued.iot.monitoring.controller;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.service.AlertService;
import jakarta.validation.Valid;
import java.util.UUID;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/alerts")
public class AlertController {

    private final AlertService alertService;

    public AlertController(AlertService alertService) {
        this.alertService = alertService;
    }

    @PostMapping
    public Alert saveAlert(@Valid @RequestBody AlertDto alertDto) {
        return alertService.saveAlert(alertDto);
    }

    @GetMapping("/latest")
    public AlertDto getLatestAlert(@RequestParam UUID sensorId) {
        return alertService.findLastAlertBySensorId(sensorId);
    }
}
