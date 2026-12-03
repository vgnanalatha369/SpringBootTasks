package com.college.vehicle.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.college.vehicle.entity.VehicleService;
import com.college.vehicle.repository.VehicleServiceRepository;

@Repository
public class VehicleServiceDAO {

    private final VehicleServiceRepository repository;

    public VehicleServiceDAO(VehicleServiceRepository repository) {
        this.repository = repository;
    }

    public VehicleService save(VehicleService service) {
        return repository.save(service);
    }

    public List<VehicleService> findAll() {
        return repository.findAll();
    }

    public Optional<VehicleService> findById(int id) {
        return repository.findById(id);
    }

    public void deleteById(int id) {
        repository.deleteById(id);
    }

    public List<VehicleService> findByVehicleNumber(String number) {
        return repository.findByVehicleNumberIgnoreCase(number);
    }

    public List<VehicleService> findByStatus(String status) {
        return repository.findByServiceStatusIgnoreCase(status);
    }

    public List<VehicleService> findByCustomerName(String name) {
        return repository.findByCustomerNameContainingIgnoreCase(name);
    }
}