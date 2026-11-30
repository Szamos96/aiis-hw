package com.aldisued.iot.monitoring.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@Profile("local")
public class LocalKafkaTopicConfiguration {

    @Bean
    public NewTopic sensorReadingTopic() {
        return TopicBuilder.name("sensor-reading")
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic sensorAlertsTopic() {
        return TopicBuilder.name("sensor-alerts")
                .partitions(1)
                .replicas(1)
                .build();
    }
}