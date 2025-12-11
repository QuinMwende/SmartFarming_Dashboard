package com.smartfarming.repository;

import com.smartfarming.model.Sensor;
import com.smartfarming.model.SensorReading;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface SensorReadingRepository extends JpaRepository<SensorReading, Long> {
    List<SensorReading> findBySensorIdOrderByTimestampDesc(Long sensorId, Pageable pageable);
    
    List<SensorReading> findBySensorIdAndTimestampBetween(
        Long sensorId, 
        LocalDateTime start, 
        LocalDateTime end
    );
    
    SensorReading findFirstBySensorIdOrderByTimestampDesc(Long sensorId);
}
