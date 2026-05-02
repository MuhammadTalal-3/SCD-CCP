package com.example.ingestion_service.controller;

import com.example.ingestion_service.service.IngestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ingestion")
public class IngestionController {

    @Autowired
    private IngestionService ingestionService;

    @PostMapping("/trigger")
    public String triggerManually() {
        ingestionService.fetchThreatData();
        return "Manual fetch triggered!";
    }
}