package com.example.extraction_service;


import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ExtractionServiceApplication {
	public static void main(String[] args) {
		SpringApplication.run(ExtractionServiceApplication.class, args);
		System.out.println("✅ Extraction Service Started!");
	}
}