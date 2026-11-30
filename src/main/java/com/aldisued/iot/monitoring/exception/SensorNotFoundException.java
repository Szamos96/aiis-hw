package com.aldisued.iot.monitoring.exception;

public class SensorNotFoundException extends RuntimeException {

    public SensorNotFoundException(String id) {
        super("Sensor with '%s' is not found".formatted(id));
    }
}
