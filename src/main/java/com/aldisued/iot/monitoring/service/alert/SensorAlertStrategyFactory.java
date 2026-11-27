package com.aldisued.iot.monitoring.service.alert;

import com.aldisued.iot.monitoring.entity.SensorType;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

@Component
public class SensorAlertStrategyFactory {

    private final Map<SensorType, SensorAlertStrategy> strategies;

    public SensorAlertStrategyFactory(List<SensorAlertStrategy> strategyList) {

        this.strategies =
                strategyList.stream()
                        .collect(
                                Collectors.toMap(
                                        SensorAlertStrategy::getSensorType, Function.identity()));
    }

    public SensorAlertStrategy getStrategy(SensorType type) {
        return strategies.get(type);
    }
}
