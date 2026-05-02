package com.example.ranking_service.service;



import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class RankingProcessor {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "extracted-iocs", groupId = "ranking-group")
    public void rankIOC(String extractedMessage) {
        System.out.println("📥 Received for ranking: " + extractedMessage);

        try {
            JsonNode jsonNode = objectMapper.readTree(extractedMessage);
            String iocValue = jsonNode.get("iocValue").asText();
            String iocType = jsonNode.get("iocType").asText();

            // Simulate calling external ranking API
            // In production, you'd call: https://api.abuseipdb.com/api/v2/check?ipAddress=xxx
            int severityScore = getSeverityFromAPI(iocValue);

            // Create enriched message with severity
            String enrichedMessage = String.format(
                    "{\"iocValue\":\"%s\",\"iocType\":\"%s\",\"severityScore\":%d}",
                    iocValue, iocType, severityScore
            );

            kafkaTemplate.send("enriched-iocs", enrichedMessage);
            System.out.println("✅ Ranked and sent: " + iocValue + " | Severity: " + severityScore);

        } catch (Exception e) {
            System.err.println("Ranking error: " + e.getMessage());
        }
    }

    private int getSeverityFromAPI(String iocValue) {
        // Mock API call - returns random severity 1-10
        // Replace with actual API call:
        /*
        String url = "https://api.abuseipdb.com/api/v2/check?ipAddress=" + iocValue;
        HttpHeaders headers = new HttpHeaders();
        headers.set("Key", "YOUR_API_KEY");
        HttpEntity<String> entity = new HttpEntity<>(headers);
        ResponseEntity<String> response = restTemplate.exchange(url, HttpMethod.GET, entity, String.class);
        // Parse response and return score
        */

        // Mock implementation for demo
        int mockScore = (int)(Math.random() * 10) + 1;
        return mockScore;
    }
}
