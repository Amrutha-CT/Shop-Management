package com.iron.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.iron.entity.ClothRate;
import com.iron.repository.ClothRateRepository;

@Service
public class ClothRateServiceImpl implements ClothRateService {

    @Autowired
    private ClothRateRepository clothRateRepository;

    @Override
    public List<ClothRate> getAllClothRates() {
        return clothRateRepository.findAll();
    }
    @Override
    public void saveClothRate(ClothRate clothRate) {
        clothRateRepository.save(clothRate);
    }

    @Override
    public void deleteClothRateById(Long id) {
        clothRateRepository.deleteById(id);
    }

    @Override
    public ClothRate getClothRateById(Long id) {
        return clothRateRepository.findById(id).orElse(null);
    }
}