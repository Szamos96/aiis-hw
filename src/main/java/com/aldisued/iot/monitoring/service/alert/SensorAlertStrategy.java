package com.aldisued.iot.monitoring.service.alert;

import com.aldisued.iot.monitoring.entity.SensorType;

public interface SensorAlertStrategy {
    SensorType getSensorType();

    boolean evaluate(double value);

    String message();
}
