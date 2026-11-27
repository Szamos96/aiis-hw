package com.aldisued.iot.monitoring.service.alert;

import com.aldisued.iot.monitoring.entity.SensorType;
import org.springframework.stereotype.Component;

@Component
public class TemperatureAlertStrategy implements SensorAlertStrategy {
    @Override
    public SensorType getSensorType() {
        return SensorType.TEMPERATURE;
    }

    @Override
    public boolean evaluate(double value) {
        return (value > 40.0 || value < -20.0);
    }

    @Override
    public String message() {
        return "Temperature out of range: %s";
    }
}
