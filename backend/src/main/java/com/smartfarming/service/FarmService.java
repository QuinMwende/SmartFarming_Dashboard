package com.smartfarming.service;

import com.smartfarming.model.Farm;

import java.util.List;

public interface FarmService {
    List<Farm> getAllFarms();
    Farm getFarmById(Long id);
    Farm createFarm(Farm farm);
    Farm updateFarm(Long id, Farm farmDetails);
    void deleteFarm(Long id);
}
