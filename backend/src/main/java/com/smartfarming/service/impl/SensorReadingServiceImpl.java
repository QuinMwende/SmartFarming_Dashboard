package com.smartfarming.service.impl;

import com.smartfarming.exception.ResourceNotFoundException;
import com.smartfarming.model.Sensor;
import com.smartfarming.model.SensorReading;
import com.smartfarming.repository.SensorReadingRepository;
import com.smartfarming.repository.SensorRepository;
import com.smartfarming.service.SensorReadingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@Transactional
public class SensorReadingServiceImpl implements SensorReadingService {

    private final SensorReadingRepository sensorReadingRepository;
    private final SensorRepository sensorRepository;

    @Autowired
    public SensorReadingServiceImpl(
            SensorReadingRepository sensorReadingRepository,
            SensorRepository sensorRepository) {
        this.sensorReadingRepository = sensorReadingRepository;
        this.sensorRepository = sensorRepository;
    }

    @Override
    public List<SensorReading> getReadingsBySensorId(Long sensorId, int limit) {
        // Verify sensor exists
        if (!sensorRepository.existsById(sensorId)) {
            throw new ResourceNotFoundException("Sensor", "id", sensorId);
        }
        
        Pageable pageable = PageRequest.of(0, limit);
        return sensorReadingRepository.findBySensorIdOrderByTimestampDesc(sensorId, pageable);
    }

    @Override
    public List<SensorReading> getReadingsBySensorIdAndTimeRange(
            Long sensorId, 
            LocalDateTime startTime, 
            LocalDateTime endTime) {
        
        // Verify sensor exists
        if (!sensorRepository.existsById(sensorId)) {
            throw new ResourceNotFoundException("Sensor", "id", sensorId);
        }
        
        return sensorReadingRepository.findBySensorIdAndTimestampBetween(
            sensorId, 
            startTime, 
            endTime
        );
    }

    @Override
    public SensorReading getLatestReadingBySensorId(Long sensorId) {
        // Verify sensor exists
        if (!sensorRepository.existsById(sensorId)) {
            throw new ResourceNotFoundException("Sensor", "id", sensorId);
        }
        
        return sensorReadingRepository.findFirstBySensorIdOrderByTimestampDesc(sensorId);
    }

    @Override
    public SensorReading createReading(SensorReading reading) {
        // Verify sensor exists
        Long sensorId = reading.getSensor().getId();
        Sensor sensor = sensorRepository.findById(sensorId)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", "id", sensorId));
        
        reading.setSensor(sensor);
        reading.setTimestamp(LocalDateTime.now());
        
        return sensorReadingRepository.save(reading);
    }

    @Override
    public void deleteReading(Long id) {
        SensorReading reading = sensorReadingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SensorReading", "id", id));
        
        sensorReadingRepository.delete(reading);
    }

    @Override
    public Double getAverageReadingValue(Long sensorId, LocalDateTime startTime, LocalDateTime endTime) {
        // Verify sensor exists
        if (!sensorRepository.existsById(sensorId)) {
            throw new ResourceNotFoundException("Sensor", "id", sensorId);
        }
        
        List<SensorReading> readings = sensorReadingRepository.findBySensorIdAndTimestampBetween(
            sensorId, 
            startTime, 
            endTime
        );
        
        if (readings.isEmpty()) {
            return null;
        }
        
        return readings.stream()
                .mapToDouble(SensorReading::getValue)
                .average()
                .orElse(0.0);
    }
}
