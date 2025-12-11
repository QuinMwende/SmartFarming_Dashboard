package com.smartfarming.service.impl;

import com.smartfarming.exception.ResourceNotFoundException;
import com.smartfarming.model.Farm;
import com.smartfarming.model.Sensor;
import com.smartfarming.repository.FarmRepository;
import com.smartfarming.repository.SensorRepository;
import com.smartfarming.service.SensorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SensorServiceImpl implements SensorService {

    private final SensorRepository sensorRepository;
    private final FarmRepository farmRepository;

    @Autowired
    public SensorServiceImpl(SensorRepository sensorRepository, FarmRepository farmRepository) {
        this.sensorRepository = sensorRepository;
        this.farmRepository = farmRepository;
    }

    @Override
    public List<Sensor> getAllSensors() {
        return sensorRepository.findAll();
    }

    @Override
    public Sensor getSensorById(Long id) {
        return sensorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", "id", id));
    }

    @Override
    public List<Sensor> getSensorsByFarmId(Long farmId) {
        return sensorRepository.findByFarmId(farmId);
    }

    @Override
    public Sensor createSensor(Sensor sensor) {
        // Ensure the farm exists
        Farm farm = farmRepository.findById(sensor.getFarm().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Farm", "id", sensor.getFarm().getId()));
        
        sensor.setFarm(farm);
        return sensorRepository.save(sensor);
    }

    @Override
    public Sensor updateSensor(Long id, Sensor sensorDetails) {
        Sensor sensor = sensorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", "id", id));
        
        sensor.setName(sensorDetails.getName());
        sensor.setType(sensorDetails.getType());
        sensor.setLocation(sensorDetails.getLocation());
        sensor.setActive(sensorDetails.isActive());
        
        // Update farm if it's being changed
        if (sensorDetails.getFarm() != null && 
            !sensor.getFarm().getId().equals(sensorDetails.getFarm().getId())) {
            Farm farm = farmRepository.findById(sensorDetails.getFarm().getId())
                    .orElseThrow(() -> new ResourceNotFoundException("Farm", "id", sensorDetails.getFarm().getId()));
            sensor.setFarm(farm);
        }
        
        return sensorRepository.save(sensor);
    }

    @Override
    public void deleteSensor(Long id) {
        Sensor sensor = sensorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sensor", "id", id));
        
        sensorRepository.delete(sensor);
    }

    @Override
    public List<Sensor> getSensorsByType(String type) {
        try {
            Sensor.SensorType sensorType = Sensor.SensorType.valueOf(type.toUpperCase());
            return sensorRepository.findByType(sensorType);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid sensor type: " + type);
        }
    }
}
