package com.smartfarming.repository;

import com.smartfarming.model.Sensor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SensorRepository extends JpaRepository<Sensor, Long> {
    List<Sensor> findByFarmId(Long farmId);
    List<Sensor> findByType(Sensor.SensorType type);
}
