package com.aldisued.iot.monitoring.additonal;

import static org.awaitility.Awaitility.await;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import com.aldisued.iot.monitoring.IntegrationTestBase;
import com.aldisued.iot.monitoring.dto.SensorReadingDto;
import com.aldisued.iot.monitoring.service.SensorReadingService;
import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Stream;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

class SensorReadingKafkaListenerTest extends IntegrationTestBase {

    private static final String TOPIC = "sensor-reading";

    @Autowired private KafkaTemplate<String, SensorReadingDto> kafkaTemplate;

    @MockitoBean private SensorReadingService sensorReadingService;

    @Test
    void shouldProcessValidMessage(){
        var validDto = new SensorReadingDto(UUID.randomUUID(), 10.0, LocalDateTime.now());

        kafkaTemplate.send(TOPIC, validDto);

        await().atMost(15, TimeUnit.SECONDS)
                .untilAsserted(() -> verify(sensorReadingService).saveSensorReading(any()));
    }

    @ParameterizedTest(name = "Should reject message when {0} is null")
    @MethodSource("invalidSensorReadings")
    void shouldRejectInvalidMessage(SensorReadingDto invalidDto){
        kafkaTemplate.send(TOPIC, invalidDto);

        await().atMost(15, TimeUnit.SECONDS)
                .untilAsserted(() -> verifyNoInteractions(sensorReadingService));
    }

    static Stream<Named<SensorReadingDto>> invalidSensorReadings() {
        var sensorId = UUID.randomUUID();
        var value = 10.0;
        var timestamp = LocalDateTime.now();

        return Stream.of(
                Named.of("sensorId", new SensorReadingDto(null, value, timestamp)),
                Named.of("value", new SensorReadingDto(sensorId, null, timestamp)),
                Named.of("timestamp", new SensorReadingDto(sensorId, value, null)));
    }
}
