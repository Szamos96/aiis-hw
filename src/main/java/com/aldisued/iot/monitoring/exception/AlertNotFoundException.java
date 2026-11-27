package com.aldisued.iot.monitoring.exception;

public class AlertNotFoundException extends RuntimeException {

    public AlertNotFoundException() {
        super("Alert is not found");
    }

    public AlertNotFoundException(String id) {
        super("Alert with '%s' is not found".formatted(id));
    }
}
