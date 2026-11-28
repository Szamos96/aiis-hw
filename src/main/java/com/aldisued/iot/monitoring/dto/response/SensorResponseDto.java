package com.aldisued.iot.monitoring.dto.response;

import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.entity.SensorType;

import java.util.UUID;

public record SensorResponseDto(
    UUID id,
    String name,
    SensorType type)
{
    public static SensorResponseDto from(Sensor sensor) {
        return new SensorResponseDto(sensor.getId(), sensor.getName(), sensor.getType());
    }
}
