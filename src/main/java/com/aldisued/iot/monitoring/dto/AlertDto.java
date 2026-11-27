package com.aldisued.iot.monitoring.dto;

import com.aldisued.iot.monitoring.entity.Alert;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.UUID;

public record AlertDto(
        @NotNull(message = "Sensor ID is required") UUID sensorId,
        @NotNull(message = "Alert message is required") String message,
        @NotNull(message = "Alert timestamp is required") LocalDateTime timestamp) {

    public static AlertDto from(Alert alert) {
        return new AlertDto(alert.getSensor().getId(), alert.getMessage(), alert.getTimestamp());
    }
}
