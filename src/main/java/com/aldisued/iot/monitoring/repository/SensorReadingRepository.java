package com.aldisued.iot.monitoring.repository;

import com.aldisued.iot.monitoring.entity.SensorReading;
import com.aldisued.iot.monitoring.entity.SensorType;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface SensorReadingRepository extends JpaRepository<SensorReading, String> {

    @Query(
            """
            SELECT AVG(sr.value)
            FROM SensorReading sr
            WHERE sr.timestamp BETWEEN :startDate AND :endDate
              AND sr.sensor.type = :sensorType
            """)
    Optional<Double> findAverageValueByTimestampAndSensorType(
            LocalDateTime startDate, LocalDateTime endDate, SensorType sensorType);

    @Query(
            """
            SELECT sr.value
            FROM SensorReading sr
            WHERE sr.timestamp BETWEEN :startDate AND :endDate
              AND sr.sensor.type = :sensorType
            ORDER BY sr.timestamp ASC
            """)
    List<Double> findValuesByTimestampAndSensorType(
            LocalDateTime startDate, LocalDateTime endDate, SensorType sensorType);
}
