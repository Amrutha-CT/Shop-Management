package com.iron.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.iron.entity.ClothRate;

public interface ClothRateRepository extends JpaRepository<ClothRate, Long> {
}
