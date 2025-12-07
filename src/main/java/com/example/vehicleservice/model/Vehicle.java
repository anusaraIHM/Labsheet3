package com.example.vehicleservice.model;

import jakarta.persistence.*;

@Entity
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;          // primary key

    private Long serviceId;   // unique service id
    private String vehicleType; // Car, Van, Bike, Truck, etc.
    private Integer serviceYear; // e.g., 2023

    // default constructor
    public Vehicle() {}

    // constructor with fields (optional)
    public Vehicle(Long serviceId, String vehicleType, Integer serviceYear) {
        this.serviceId = serviceId;
        this.vehicleType = vehicleType;
        this.serviceYear = serviceYear;
    }

    // getters and setters
    public Long getId() { return id; }

    public Long getServiceId() { return serviceId; }
    public void setServiceId(Long serviceId) { this.serviceId = serviceId; }

    public String getVehicleType() { return vehicleType; }
    public void setVehicleType(String vehicleType) { this.vehicleType = vehicleType; }

    public Integer getServiceYear() { return serviceYear; }
    public void setServiceYear(Integer serviceYear) { this.serviceYear = serviceYear; }
}
