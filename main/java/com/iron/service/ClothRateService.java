package com.iron.service;

import java.util.List;
import com.iron.entity.ClothRate;

public interface ClothRateService {
    List<ClothRate> getAllClothRates();
    void saveClothRate(ClothRate clothRate); 
    void deleteClothRateById(Long id);       
    ClothRate getClothRateById(Long id);
}