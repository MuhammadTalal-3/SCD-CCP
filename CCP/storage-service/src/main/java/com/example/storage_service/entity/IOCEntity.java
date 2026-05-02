package com.example.storage_service.entity;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ioc_records")
public class IOCEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String iocValue;
    
    @Column(nullable = false)
    private String iocType;
    
    private Integer severityScore;
    
    private LocalDateTime createdAt;
    
    public IOCEntity() {}
    
    public IOCEntity(String iocValue, String iocType, Integer severityScore) {
        this.iocValue = iocValue;
        this.iocType = iocType;
        this.severityScore = severityScore;
        this.createdAt = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getIocValue() { return iocValue; }
    public void setIocValue(String iocValue) { this.iocValue = iocValue; }
    
    public String getIocType() { return iocType; }
    public void setIocType(String iocType) { this.iocType = iocType; }
    
    public Integer getSeverityScore() { return severityScore; }
    public void setSeverityScore(Integer severityScore) { this.severityScore = severityScore; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}