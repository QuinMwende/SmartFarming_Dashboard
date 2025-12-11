package com.smartfarming.model;

import lombok.Data;
import javax.persistence.*;

@Entity
@Table(name = "sensors")
@Data
public class Sensor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Enumerated(EnumType.STRING)
    private SensorType type;
    
    private String location;
    private boolean active = true;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "farm_id", nullable = false)
    private Farm farm;
    
    @OneToMany(mappedBy = "sensor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SensorReading> readings;
    
    public enum SensorType {
        TEMPERATURE,
        HUMIDITY,
        SOIL_MOISTURE,
        LIGHT_INTENSITY
    }
    
    public Sensor() {
    }
    
    public Sensor(String name, SensorType type, String location, Farm farm) {
        this.name = name;
        this.type = type;
        this.location = location;
        this.farm = farm;
    }
}
