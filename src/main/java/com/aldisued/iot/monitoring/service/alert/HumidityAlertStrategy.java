package com.aldisued.iot.monitoring.service.alert;

import com.aldisued.iot.monitoring.entity.SensorType;
import org.springframework.stereotype.Component;

@Component
public class HumidityAlertStrategy implements SensorAlertStrategy {
    @Override
    public SensorType getSensorType() {
        return SensorType.HUMIDITY;
    }

    @Override
    public boolean evaluate(double value) {
        return value > 90.0;
    }

    @Override
    public String message() {
        return "Humidity too high: %s";
    }
}
