package com.example.car_rental.service;

import com.example.car_rental.dao.VehicleDAO;
import com.example.car_rental.entity.Vehicle;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleDAO vehicleDAO;

    @Autowired
    public VehicleService(VehicleDAO vehicleDAO) {
        this.vehicleDAO = vehicleDAO;
    }

    public List<Vehicle> getAllVehicles() {
        return vehicleDAO.findAll();
    }

    public Vehicle getVehicleById(Long id) {
        return vehicleDAO.findById(id);
    }

    @Transactional
    public Vehicle saveVehicle(Vehicle vehicle) {
        return vehicleDAO.save(vehicle);
    }

    @Transactional
    public void deleteVehicle(Long id) {
        vehicleDAO.delete(id);
    }

    public List<Vehicle> getAvailableVehicles() {
        return vehicleDAO.findAvailableVehicles();
    }
}