package com.example.vehicleservice.controller;

import com.example.vehicleservice.model.Vehicle;
import com.example.vehicleservice.repository.VehicleRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class VehicleController {

    private final VehicleRepository vehicleRepository;

    public VehicleController(VehicleRepository vehicleRepository) {
        this.vehicleRepository = vehicleRepository;
    }

    // ---------- Q1: Get all vehicles by year ----------
    // Example URL: GET /vehicles/by-year/2023
    @GetMapping("/by-year/{year}")
    public List<Vehicle> getVehiclesByYear(@PathVariable("year") Integer year) {
        return vehicleRepository.findByServiceYear(year);
    }

    // ---------- Q2: Get ONLY vehicle type by serviceId ----------
    // Example URL: GET /vehicles/type/1001
    @GetMapping("/type/{serviceId}")
    public ResponseEntity<String> getVehicleTypeByServiceId(@PathVariable("serviceId") Long serviceId) {
        String vehicleType = vehicleRepository.findVehicleTypeByServiceId(serviceId);

        if (vehicleType == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(vehicleType);
    }

    // ---------- Q3: Delete all vehicle records by year ----------
    // Example URL: DELETE /vehicles/by-year/2022
    @DeleteMapping("/by-year/{year}")
    public ResponseEntity<String> deleteVehiclesByYear(@PathVariable("year") Integer year) {

        // 1) Find all vehicles for that year
        List<Vehicle> vehicles = vehicleRepository.findByServiceYear(year);

        // 2) Count them
        int count = vehicles.size();

        // 3) Delete them
        vehicleRepository.deleteAll(vehicles);

        // 4) Return message
        String message = count + " vehicle(s) deleted for year " + year;
        return ResponseEntity.ok(message);
    }
}
