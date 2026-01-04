package com.example.car_rental.dao;

import com.example.car_rental.entity.Vehicle;
import java.util.List;

public interface VehicleDAO {

    List<Vehicle> findAll();

    Vehicle findById(Long id);

    Vehicle save(Vehicle vehicle);

    void delete(Long id);

    List<Vehicle> findAvailableVehicles();
}