package com.smartfarming.model;

import lombok.Data;
import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "farms")
@Data
public class Farm {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    private String location;
    private Double areaInHectares;
    
    @OneToMany(mappedBy = "farm", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Sensor> sensors;
    
    // Default constructor for JPA
    public Farm() {
    }
    
    public Farm(String name, String location, Double areaInHectares) {
        this.name = name;
        this.location = location;
        this.areaInHectares = areaInHectares;
    }
}
