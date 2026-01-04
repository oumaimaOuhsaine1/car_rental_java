package com.example.car_rental.config;

import com.example.car_rental.entity.Vehicle;
import com.example.car_rental.service.VehicleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final VehicleService vehicleService;

    @Autowired
    public DataInitializer(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifie si des données existent déjà
        if (vehicleService.getAllVehicles().isEmpty()) {

            System.out.println("🚗 Insertion des données initiales...");

            vehicleService.saveVehicle(new Vehicle(
                    "Toyota", "Corolla", 50.0, true, LocalDate.of(2024, 12, 15)
            ));

            vehicleService.saveVehicle(new Vehicle(
                    "Ford", "Fiesta", 45.0, false, LocalDate.of(2024, 11, 20)
            ));

            vehicleService.saveVehicle(new Vehicle(
                    "Honda", "Civic", 55.0, true, LocalDate.of(2025, 1, 10)
            ));

            vehicleService.saveVehicle(new Vehicle(
                    "Renault", "Clio", 40.0, false, LocalDate.of(2024, 10, 5)
            ));

            vehicleService.saveVehicle(new Vehicle(
                    "BMW", "Serie 3", 80.0, true, LocalDate.of(2025, 1, 1)
            ));

            System.out.println(" Données initiales insérées avec succès !");
        } else {
            System.out.println(" Les données existent déjà dans la base.");
        }
    }
}