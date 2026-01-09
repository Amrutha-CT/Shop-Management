package com.iron.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cloth_rate")
public class ClothRate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cloth_name", nullable = false, unique = true)
    private String clothName;

    @Column(nullable = false)
    private double rate;

    // Constructors
    public ClothRate() {}

    public ClothRate(String clothName, double rate) {
        this.clothName = clothName;
        this.rate = rate;
    }

    // Getters & Setters
    public void setId(Long id) {
        this.id = id;
    }
    public Long getId() {
        return id;
    }

    public String getClothName() {
        return clothName;
    }

    public void setClothName(String clothName) {
        this.clothName = clothName;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }
}
