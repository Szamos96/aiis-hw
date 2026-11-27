package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.entity.Alert;
import com.aldisued.iot.monitoring.exception.AlertNotFoundException;
import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import com.aldisued.iot.monitoring.repository.AlertRepository;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import java.util.UUID;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AlertService {

    private final AlertRepository alertRepository;
    private final SensorRepository sensorRepository;
    private final KafkaTemplate<String, AlertDto> kafkaTemplate;

    public AlertService(
            AlertRepository alertRepository,
            SensorRepository sensorRepository,
            KafkaTemplate<String, AlertDto> kafkaTemplate) {
        this.alertRepository = alertRepository;
        this.sensorRepository = sensorRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    public Alert saveAlert(AlertDto alertDto) {
        var sensor =
                sensorRepository
                        .findById(alertDto.sensorId())
                        .orElseThrow(() ->
                                new SensorNotFoundException(
                                        String.format(
                                                "Sensor with ID %s was not found",
                                                alertDto.sensorId())));

        Alert alert =
                alertRepository.save(new Alert(alertDto.message(), alertDto.timestamp(), sensor));

        kafkaTemplate.send("alerts", alertDto);

        return alert;
    }

    @Transactional(readOnly = true)
    public AlertDto findLastAlertBySensorId(UUID sensorId) {
        if (!sensorRepository.existsById(sensorId)) {
            throw new SensorNotFoundException(sensorId.toString());
        }

        return AlertDto.from(
                alertRepository
                        .findFirstBySensorIdOrderByTimestampDesc(sensorId)
                        .orElseThrow(AlertNotFoundException::new));
    }
}
