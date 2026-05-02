package com.example.query_service.repository;

import com.example.query_service.entity.IOCEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface IOCRepository extends JpaRepository<IOCEntity, Long> {
    List<IOCEntity> findBySeverityScoreGreaterThanEqual(int threshold);
    List<IOCEntity> findByIocType(String iocType);
}