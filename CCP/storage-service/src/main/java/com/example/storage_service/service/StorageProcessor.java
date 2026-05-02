package com.example.storage_service.service;


import com.example.storage_service.entity.IOCEntity;
import com.example.storage_service.repository.IOCRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class StorageProcessor {

    @Autowired
    private IOCRepository repository;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "enriched-iocs", groupId = "storage-group")
    public void storeInDatabase(String enrichedMessage) {
        System.out.println("💾 Saving to database: " + enrichedMessage);

        try {
            JsonNode jsonNode = objectMapper.readTree(enrichedMessage);
            String iocValue = jsonNode.get("iocValue").asText();
            String iocType = jsonNode.get("iocType").asText();
            int severityScore = jsonNode.get("severityScore").asInt();

            IOCEntity entity = new IOCEntity(iocValue, iocType, severityScore);
            repository.save(entity);

            System.out.println("✅ Saved to MySQL: " + iocValue);

        } catch (Exception e) {
            System.err.println("Database save error: " + e.getMessage());
        }
    }
}
