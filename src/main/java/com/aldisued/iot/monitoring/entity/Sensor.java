package com.aldisued.iot.monitoring.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Table(
        name = "sensors",
        uniqueConstraints = {@UniqueConstraint(name = "uk_sensor_name", columnNames = "name")})
@Entity
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private SensorType type;

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private final List<Alert> alerts = new ArrayList<>();

    @OneToMany(mappedBy = "sensor", cascade = CascadeType.REMOVE, orphanRemoval = true)
    private final List<SensorReading> sensorReadings = new ArrayList<>();

    public Sensor() {}

    public Sensor(String name, SensorType type) {
        this.name = name;
        this.type = type;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SensorType getType() {
        return type;
    }

    public void setType(SensorType type) {
        this.type = type;
    }

    public List<Alert> getAlerts() {
        return alerts;
    }

    public void addAlert(Alert alert) {
        if (alert == null || alerts.contains(alert)) {
            return;
        }

        if (alert.getSensor() != null) {
            alert.getSensor().removeAlert(alert);
        }

        alerts.add(alert);
        alert.setSensor(this);
    }

    public void removeAlert(Alert alert) {
        if (alert == null) {
            return;
        }

        if (alerts.remove(alert)) {
            alert.setSensor(null);
        }
    }

    public List<SensorReading> getSensorReadings() {
        return sensorReadings;
    }

    public void addSensorReading(SensorReading sensorReading) {
        if (sensorReading == null || sensorReadings.contains(sensorReading)) {
            return;
        }

        if (sensorReading.getSensor() != null) {
            sensorReading.getSensor().removeSensorReading(sensorReading);
        }

        sensorReadings.add(sensorReading);
        sensorReading.setSensor(this);
    }

    public void removeSensorReading(SensorReading sensorReading) {
        if (sensorReading == null) {
            return;
        }

        if (sensorReadings.remove(sensorReading)) {
            sensorReading.setSensor(null);
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Sensor sensor = (Sensor) o;
        return Objects.equals(id, sensor.id)
                && Objects.equals(name, sensor.name)
                && type == sensor.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type);
    }
}
