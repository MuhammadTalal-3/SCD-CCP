package com.example.extraction_service.service;



import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.regex.Pattern;

@Service
public class ExtractionProcessor {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    // Regex patterns for validation
    private final Pattern IP_PATTERN = Pattern.compile(
            "^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$"
    );

    private final Pattern DOMAIN_PATTERN = Pattern.compile(
            "^((?!-)[A-Za-z0-9-]{1,63}(?<!-)\\.)+[A-Za-z]{2,}$"
    );

    @KafkaListener(topics = "raw-iocs", groupId = "extraction-group")
    public void extractAndValidate(String rawIOCMessage) {
        System.out.println("📥 Received raw IOC: " + rawIOCMessage);

        try {
            JsonNode jsonNode = objectMapper.readTree(rawIOCMessage);
            String type = jsonNode.get("type").asText();
            String value = jsonNode.get("value").asText();

            // Validate based on type
            boolean isValid = false;
            if (type.equals("ip")) {
                isValid = IP_PATTERN.matcher(value).matches();
            } else if (type.equals("domain")) {
                isValid = DOMAIN_PATTERN.matcher(value).matches();
            }

            if (isValid) {
                // Create enriched message with extraction metadata
                String extractedMessage = String.format(
                        "{\"iocValue\":\"%s\",\"iocType\":\"%s\",\"status\":\"VALIDATED\"}",
                        value, type.toUpperCase()
                );

                kafkaTemplate.send("extracted-iocs", extractedMessage);
                System.out.println("✅ Valid and sent to extracted topic: " + value);
            } else {
                System.out.println("❌ Invalid IOC rejected: " + value);
            }

        } catch (Exception e) {
            System.err.println("Error processing message: " + e.getMessage());
        }
    }
}
