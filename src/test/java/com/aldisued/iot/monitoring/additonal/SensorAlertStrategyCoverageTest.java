package com.aldisued.iot.monitoring.additonal;

import static org.assertj.core.api.Assertions.assertThat;

import com.aldisued.iot.monitoring.IntegrationTestBase;
import com.aldisued.iot.monitoring.entity.SensorType;
import com.aldisued.iot.monitoring.service.alert.SensorAlertStrategyFactory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class SensorAlertStrategyCoverageTest extends IntegrationTestBase {

    @Autowired private SensorAlertStrategyFactory strategyFactory;

    @Test
    void shouldHaveStrategyForEverySensorType() {
        for (SensorType sensorType : SensorType.values()) {
            assertThat(strategyFactory.getStrategy(sensorType))
                    .as("No strategy found for sensor type:" + sensorType)
                    .isNotNull();
        }
    }
}
