package com.aldisued.iot.monitoring.configuration;

import com.aldisued.iot.monitoring.exception.SensorNotFoundException;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListenerConfigurer;
import org.springframework.kafka.config.KafkaListenerEndpointRegistrar;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.messaging.handler.annotation.support.MethodArgumentNotValidException;
import org.springframework.util.backoff.FixedBackOff;
import org.springframework.validation.Validator;

@Configuration
public class KafkaConsumerConfiguration implements KafkaListenerConfigurer {

    private final Validator validator;

    public KafkaConsumerConfiguration(Validator validator) {
        this.validator = validator;
    }

    @Override
    public void configureKafkaListeners(KafkaListenerEndpointRegistrar registrar) {
        registrar.setValidator(validator);
    }

    @Bean
    public DefaultErrorHandler kafkaErrorHandler() {
        var errorHandler = new DefaultErrorHandler(new FixedBackOff(2000, 3L));

        errorHandler.addNotRetryableExceptions(
                SensorNotFoundException.class, MethodArgumentNotValidException.class);

        return errorHandler;
    }
}
