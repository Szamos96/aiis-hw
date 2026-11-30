package com.aldisued.iot.monitoring.dto.response;

import com.aldisued.iot.monitoring.entity.SensorReading;

import java.time.LocalDateTime;
import java.util.UUID;


public record SensorReadingResponseDto(
        Long id,
        Double value,
        LocalDateTime timestamp,
        UUID sensorId) {
    public static SensorReadingResponseDto from(SensorReading alert) {
        return new SensorReadingResponseDto(alert.getId(), alert.getValue(), alert.getTimestamp(), alert.getSensor().getId());
    }
}