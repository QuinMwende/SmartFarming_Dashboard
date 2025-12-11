package com.smartfarming.controller;

import com.smartfarming.dto.FarmDTO;
import com.smartfarming.service.FarmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/farms")
public class FarmController {

    private final FarmService farmService;

    @Autowired
    public FarmController(FarmService farmService) {
        this.farmService = farmService;
    }

    @GetMapping
    public List<FarmDTO> getAllFarms() {
        return farmService.getAllFarms();
    }

    @GetMapping("/{id}")
    public ResponseEntity<FarmDTO> getFarmById(@PathVariable Long id) {
        return ResponseEntity.ok(farmService.getFarmById(id));
    }

    @PostMapping
    public FarmDTO createFarm(@Valid @RequestBody FarmDTO farmDTO) {
        return farmService.createFarm(farmDTO);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FarmDTO> updateFarm(
            @PathVariable Long id,
            @Valid @RequestBody FarmDTO farmDTO) {
        return ResponseEntity.ok(farmService.updateFarm(id, farmDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFarm(@PathVariable Long id) {
        farmService.deleteFarm(id);
        return ResponseEntity.noContent().build();
    }
}
