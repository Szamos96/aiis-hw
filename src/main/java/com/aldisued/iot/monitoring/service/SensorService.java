package com.aldisued.iot.monitoring.service;

import com.aldisued.iot.monitoring.dto.SensorDto;
import com.aldisued.iot.monitoring.entity.Sensor;
import com.aldisued.iot.monitoring.exception.DuplicateSensorNameException;
import com.aldisued.iot.monitoring.repository.SensorRepository;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SensorService {

    private final SensorRepository sensorRepository;

    public SensorService(SensorRepository sensorRepository) {
        this.sensorRepository = sensorRepository;
    }

    @Transactional
    public Sensor saveSensor(SensorDto sensor) {

        if (sensorRepository.existsByName(sensor.name())) {
            throw new DuplicateSensorNameException(sensor.name());
        }

        Sensor savedSensor = null;
        try {
            savedSensor = sensorRepository.save(new Sensor(sensor.name(), sensor.type()));
        } catch (DataIntegrityViolationException e) {
            if (isSensorNameDuplicate(e)) {
                throw new DuplicateSensorNameException(sensor.name());
            }
            throw e;
        }
        return savedSensor;
    }

    private boolean isSensorNameDuplicate(Throwable exception) {
        Throwable current = exception;

        while (current != null) {
            if (current instanceof org.hibernate.exception.ConstraintViolationException ex) {
                return "uk_sensor_name".equals(ex.getConstraintName());
            }

            current = current.getCause();
        }

        return false;
    }
}
