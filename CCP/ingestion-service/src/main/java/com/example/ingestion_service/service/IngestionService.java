package com.example.ingestion_service.service;


import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class IngestionService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Mock API URLs (Replace with real API keys if needed)
    private final String ABUSEIPDB_URL = "https://api.abuseipdb.com/api/v2/blacklist";
    private final String ALIENVAULT_URL = "https://otx.alienvault.com/api/v1/pulses/subscribed";

    // Run every 2 minutes (for demo)
    @Scheduled(fixedDelay = 120000)
    public void fetchThreatData() {
        System.out.println("🔄 Fetching threat data from APIs...");

        // Mock data (since real APIs need API keys)
        List<String> mockIOCs = new ArrayList<>();
        mockIOCs.add("{\"type\":\"ip\",\"value\":\"185.130.5.253\"}");
        mockIOCs.add("{\"type\":\"ip\",\"value\":\"45.155.205.233\"}");
        mockIOCs.add("{\"type\":\"domain\",\"value\":\"malware-domain.com\"}");
        mockIOCs.add("{\"type\":\"domain\",\"value\":\"phishing-site.org\"}");

        // Send each IOC to Kafka
        for (String ioc : mockIOCs) {
            kafkaTemplate.send("raw-iocs", ioc);
            System.out.println("📤 Sent to Kafka: " + ioc);
        }

        System.out.println("✅ Finished fetching and sending data");
    }
}