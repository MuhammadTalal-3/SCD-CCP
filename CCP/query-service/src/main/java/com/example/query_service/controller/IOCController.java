package com.example.query_service.controller;



import com.example.query_service.entity.IOCEntity;
import com.example.query_service.repository.IOCRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/query")
public class IOCController {

    private final IOCRepository repository;

    public IOCController(IOCRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/all")
    public List<IOCEntity> getAllIOCs() {
        System.out.println("📋 Returning all IOCs");
        return repository.findAll();
    }

    @GetMapping("/high-severity")
    public List<IOCEntity> getHighSeverity() {
        System.out.println("⚠️ Returning high severity IOCs");
        return repository.findBySeverityScoreGreaterThanEqual(7);
    }

    @GetMapping("/type/{type}")
    public List<IOCEntity> getByType(@PathVariable String type) {
        System.out.println("🔍 Searching for type: " + type);
        return repository.findByIocType(type.toUpperCase());
    }

    @GetMapping("/stats")
    public Map<String, Object> getStatistics() {
        List<IOCEntity> all = repository.findAll();

        long total = all.size();
        long highSeverity = all.stream().filter(i -> i.getSeverityScore() >= 7).count();
        long ipCount = all.stream().filter(i -> i.getIocType().equals("IP")).count();
        long domainCount = all.stream().filter(i -> i.getIocType().equals("DOMAIN")).count();

        Map<String, Object> stats = new HashMap<>();
        stats.put("totalIOCs", total);
        stats.put("highSeverityCount", highSeverity);
        stats.put("ipCount", ipCount);
        stats.put("domainCount", domainCount);
        stats.put("highSeverityPercentage", total > 0 ? (highSeverity * 100.0 / total) : 0);

        return stats;
    }
}
