package com.example.car_rental.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "vehicles")
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String brand;

    @Column(nullable = false)
    private String model;

    @Column(name = "daily_rate", nullable = false)
    private Double dailyRate;

    @Column(nullable = false)
    private Boolean available;

    @Column(name = "last_service_date")
    private LocalDate lastServiceDate;

    // Constructeur vide (OBLIGATOIRE pour JPA)
    public Vehicle() {
    }

    // Constructeur avec paramètres
    public Vehicle(String brand, String model, Double dailyRate, Boolean available, LocalDate lastServiceDate) {
        this.brand = brand;
        this.model = model;
        this.dailyRate = dailyRate;
        this.available = available;
        this.lastServiceDate = lastServiceDate;
    }

    // GETTERS et SETTERS
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Double getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(Double dailyRate) {
        this.dailyRate = dailyRate;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public LocalDate getLastServiceDate() {
        return lastServiceDate;
    }

    public void setLastServiceDate(LocalDate lastServiceDate) {
        this.lastServiceDate = lastServiceDate;
    }
}