package com.aldisued.iot.monitoring.exception;

public class DuplicateSensorNameException extends RuntimeException {

    public DuplicateSensorNameException(String name) {
        super("Sensor with name '%s' already exists".formatted(name));
    }
}
