package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.SensorReadingRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import com.aldisued.iot.monitoring.service.alert.SensorAlertStrategyFactory;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@Service
@Validated
public class SensorReadingService {

    private final SensorReadingRepository sensorReadingRepository;
    private final SensorRepository sensorRepository;
    private final AlertService alertService;
    private final SensorAlertStrategyFactory strategyFactory;

    public SensorReadingService(
            SensorReadingRepository sensorReadingRepository,
            SensorRepository sensorRepository,
            AlertService alertService,
            SensorAlertStrategyFactory strategyFactory) {
        this.sensorReadingRepository = sensorReadingRepository;
        this.sensorRepository = sensorRepository;
        this.alertService = alertService;
        this.strategyFactory = strategyFactory;
    }

    @Transactional
    public SensorReading saveSensorReading(@Valid SensorReadingDto sensorReadingDto) {
        var sensor =
                sensorRepository
                        .findById(sensorReadingDto.sensorId())
                        .orElseThrow(() ->
                                new SensorNotFoundException(
                                        String.format(
                                                "Sensor with ID %s was not found",
                                                sensorReadingDto.sensorId())));

        var sensorReading =
                new SensorReading(sensorReadingDto.value(), sensorReadingDto.timestamp(), sensor);
        raiseAlertIfNecessary(sensorReading);
        return sensorReadingRepository.save(sensorReading);
    }

    private void raiseAlertIfNecessary(SensorReading sensorReading) {
        var strategy = strategyFactory.getStrategy(sensorReading.getSensor().getType());

        if (strategy.evaluate(sensorReading.getValue())) {
            var alert =
                    new AlertDto(
                            sensorReading.getSensor().getId(),
                            String.format(strategy.message(), sensorReading.getValue()),
                            sensorReading.getTimestamp());
            alertService.saveAlert(alert);
        }
    }
}
