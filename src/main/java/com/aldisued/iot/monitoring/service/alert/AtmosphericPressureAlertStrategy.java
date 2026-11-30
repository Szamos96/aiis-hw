package com.aldisued.iot.monitoring.service.alert;

import com.aldisued.iot.monitoring.entity.SensorType;
import org.springframework.stereotype.Component;

@Component
public class AtmosphericPressureAlertStrategy implements SensorAlertStrategy {
    @Override
    public SensorType getSensorType() {
        return SensorType.ATMOSPHERIC_PRESSURE;
    }

    @Override
    public boolean evaluate(double value) {
        return (value < 950.0 || value > 1050.0);
    }

    @Override
    public String message() {
        return "Pressure out of range: %s";
    }
}
