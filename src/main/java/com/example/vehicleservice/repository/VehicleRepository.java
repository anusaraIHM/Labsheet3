package com.example.vehicleservice.repository;

import com.example.vehicleservice.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Q1: list of vehicles serviced in a specific year
    List<Vehicle> findByServiceYear(Integer serviceYear);

    // Q2: only vehicleType given serviceId
    @Query("SELECT v.vehicleType FROM Vehicle v WHERE v.serviceId = :serviceId")
    String findVehicleTypeByServiceId(@Param("serviceId") Long serviceId);

    // Q3: delete all vehicle records for a given year
    Long deleteByServiceYear(Integer serviceYear);
}
