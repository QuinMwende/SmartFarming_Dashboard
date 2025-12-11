package com.smartfarming.dto;

import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Positive;

@Data
public class FarmDTO {
    private Long id;
    
    @NotBlank(message = "Farm name is required")
    private String name;
    
    private String location;
    
    @NotNull(message = "Area is required")
    @Positive(message = "Area must be a positive number")
    private Double areaInHectares;
}
