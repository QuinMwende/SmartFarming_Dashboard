package com.smartfarming.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import javax.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Data
public class SensorReadingDTO {
    private Long id;
    
    @NotNull(message = "Sensor ID is required")
    private Long sensorId;
    
    @NotNull(message = "Reading value is required")
    private Double value;
    
    @NotNull(message = "Unit is required")
    private String unit;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime timestamp;
    
    // For creating new readings, we might not need the timestamp as it's set server-side
    public SensorReadingDTO() {
        this.timestamp = LocalDateTime.now();
    }
}
