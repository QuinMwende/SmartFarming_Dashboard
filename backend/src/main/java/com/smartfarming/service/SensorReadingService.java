package com.smartfarming.service;

import com.smartfarming.model.SensorReading;

import java.time.LocalDateTime;
import java.util.List;

public interface SensorReadingService {
    List<SensorReading> getReadingsBySensorId(Long sensorId, int limit);
    List<SensorReading> getReadingsBySensorIdAndTimeRange(
        Long sensorId, 
        LocalDateTime startTime, 
        LocalDateTime endTime
    );
    SensorReading getLatestReadingBySensorId(Long sensorId);
    SensorReading createReading(SensorReading reading);
    void deleteReading(Long id);
    Double getAverageReadingValue(Long sensorId, LocalDateTime startTime, LocalDateTime endTime);
}
