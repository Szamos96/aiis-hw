package com.aldisued.iot.monitoring.service;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class MeasurementCalculatorService {

    public List<Double> filterByAverageDeviation(List<Double> values, Double deviation) {

        if (deviation < 0 || deviation > 1) {
            throw new IllegalArgumentException("Deviation must be between 0 and 1");
        }

        if (values == null || values.isEmpty()) {
            return List.of();
        }

        double average = values.stream().mapToDouble(Double::doubleValue).average().orElseThrow();

        return values.stream()
                .filter(value -> Math.abs(value - average) / average <= deviation)
                .toList();
    }
}
