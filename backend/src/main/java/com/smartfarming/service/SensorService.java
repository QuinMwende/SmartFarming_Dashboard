package com.smartfarming.service;

import com.smartfarming.model.Sensor;

import java.util.List;

public interface SensorService {
    List<Sensor> getAllSensors();
    Sensor getSensorById(Long id);
    List<Sensor> getSensorsByFarmId(Long farmId);
    Sensor createSensor(Sensor sensor);
    Sensor updateSensor(Long id, Sensor sensorDetails);
    void deleteSensor(Long id);
    List<Sensor> getSensorsByType(String type);
}
