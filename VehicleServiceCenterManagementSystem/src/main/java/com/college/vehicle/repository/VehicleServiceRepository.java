package com.college.vehicle.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.vehicle.entity.VehicleService;

public interface VehicleServiceRepository
        extends JpaRepository<VehicleService, Integer> {

    List<VehicleService> findByVehicleNumberIgnoreCase(String vehicleNumber);

    List<VehicleService> findByServiceStatusIgnoreCase(String serviceStatus);

    List<VehicleService> findByCustomerNameContainingIgnoreCase(String customerName);
}