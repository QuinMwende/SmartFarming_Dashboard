package com.smartfarming.dto;

import com.smartfarming.model.Sensor;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
public class SensorDTO {
    private Long id;
    
    @NotBlank(message = "Sensor name is required")
    private String name;
    
    @NotNull(message = "Sensor type is required")
    private Sensor.SensorType type;
    
    private String location;
    private boolean active = true;
    
    @NotNull(message = "Farm ID is required")
    private Long farmId;
}
