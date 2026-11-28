package com.aldisued.iot.monitoring.additonal;

import static org.awaitility.Awaitility.await;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import com.aldisued.iot.monitoring.IntegrationTestBase;
import com.aldisued.iot.monitoring.dto.AlertDto;
import com.aldisued.iot.monitoring.service.AlertService;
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


class AlertKafkaListenerTest extends IntegrationTestBase {

    private static final String TOPIC = "sensor-alerts";

    @Autowired private KafkaTemplate<String, AlertDto> kafkaTemplate;

    @MockitoBean private AlertService alertService;


    @Test
    void shouldProcessValidMessage(){
        var validDto = new AlertDto(UUID.randomUUID(), "Test alert message", LocalDateTime.now());

        kafkaTemplate.send(TOPIC, validDto);

        await().atMost(15, TimeUnit.SECONDS)
                .untilAsserted(() -> verify(alertService).saveAlert(any()));
    }

    @ParameterizedTest(name = "Should reject message when {0} is null")
    @MethodSource("invalidAlerts")
    void shouldRejectInvalidMessage(AlertDto invalidDto){
        kafkaTemplate.send(TOPIC, invalidDto);

        await().atMost(15, TimeUnit.SECONDS)
                .untilAsserted(() -> verifyNoInteractions(alertService));
    }

    static Stream<Named<AlertDto>> invalidAlerts() {
        var sensorId = UUID.randomUUID();
        var message = "Test alert message";
        var timestamp = LocalDateTime.now();

        return Stream.of(
                Named.of("sensorId", new AlertDto(null, message, timestamp)),
                Named.of("value", new AlertDto(sensorId, null, timestamp)),
                Named.of("timestamp", new AlertDto(sensorId, message, null)));
    }
}
