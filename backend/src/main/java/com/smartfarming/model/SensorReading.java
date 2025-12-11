package com.smartfarming.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "sensor_readings")
@Data
public class SensorReading {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;
    
    @Column(nullable = false)
    private Double value;
    
    @Column(nullable = false)
    private String unit;
    
    @Column(nullable = false)
    private LocalDateTime timestamp = LocalDateTime.now();
    
    public SensorReading() {
    }
    
    public SensorReading(Sensor sensor, Double value, String unit) {
        this.sensor = sensor;
        this.value = value;
        this.unit = unit;
    }
}
