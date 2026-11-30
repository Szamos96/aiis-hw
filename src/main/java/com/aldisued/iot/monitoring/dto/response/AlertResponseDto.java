package com.aldisued.iot.monitoring.dto.response;

import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorType;

import java.time.LocalDateTime;
import java.util.UUID;

public record AlertResponseDto(
    Long id,
    String message,
    LocalDateTime timestamp,
    UUID sensorId)
{
    public static AlertResponseDto from(Alert alert) {
        return new AlertResponseDto(alert.getId(), alert.getMessage(), alert.getTimestamp(), alert.getSensor().getId());
    }
}
