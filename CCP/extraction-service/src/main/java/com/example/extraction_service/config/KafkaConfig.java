package com.example.extraction_service.config;


import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic extractedIocsTopic() {
        return new NewTopic("extracted-iocs", 1, (short) 1);
    }
}