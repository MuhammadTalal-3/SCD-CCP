package com.example.ranking_service.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic enrichedIocsTopic() {
        return new NewTopic("enriched-iocs", 1, (short) 1);
    }
}