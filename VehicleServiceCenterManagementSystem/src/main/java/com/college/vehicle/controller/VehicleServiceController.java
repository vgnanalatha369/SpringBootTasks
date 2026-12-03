package com.college.vehicle.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.vehicle.entity.VehicleService;
import com.college.vehicle.service.VehicleServiceManager;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/vehicle-services")
public class VehicleServiceController {

    private final VehicleServiceManager service;

    public VehicleServiceController(VehicleServiceManager service) {
        this.service = service;
    }

    @PostMapping
    public VehicleService registerService(
            @Valid @RequestBody VehicleService vehicleService) {

        return service.registerService(vehicleService);
    }

    @GetMapping
    public List<VehicleService> getAllServices() {
        return service.getAllServices();
    }

    @GetMapping("/{id}")
    public VehicleService getServiceById(@PathVariable int id) {
        return service.getServiceById(id);
    }

    @PutMapping("/{id}")
    public VehicleService updateService(
            @PathVariable int id,
            @Valid @RequestBody VehicleService vehicleService) {

        return service.updateService(id, vehicleService);
    }

    @DeleteMapping("/{id}")
    public String deleteService(@PathVariable int id) {
        service.deleteService(id);
        return "Service record deleted successfully";
    }

    @GetMapping("/vehicle/{number}")
    public List<VehicleService> getServicesByVehicle(
            @PathVariable String number) {

        return service.getServicesByVehicle(number);
    }

    @GetMapping("/status/{status}")
    public List<VehicleService> getServicesByStatus(
            @PathVariable String status) {

        return service.getServicesByStatus(status);
    }

    @GetMapping("/customer/{name}")
    public List<VehicleService> getServicesByCustomer(
            @PathVariable String name) {

        return service.getServicesByCustomer(name);
    }

    @GetMapping("/pending")
    public List<VehicleService> getPendingServices() {
        return service.getPendingServices();
    }
}