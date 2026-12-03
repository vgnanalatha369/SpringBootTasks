package com.college.vehicle.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.vehicle.dao.VehicleServiceDAO;
import com.college.vehicle.entity.VehicleService;

@Service
public class VehicleServiceManager {

    private final VehicleServiceDAO dao;

    public VehicleServiceManager(VehicleServiceDAO dao) {
        this.dao = dao;
    }

    public VehicleService registerService(VehicleService service) {

        validateService(service);

        if (service.getServiceStatus() == null ||
                service.getServiceStatus().isBlank()) {
            service.setServiceStatus("PENDING");
        }

        validateStatus(service.getServiceStatus());

        service.setServiceStatus(service.getServiceStatus().toUpperCase());

        return dao.save(service);
    }

    public List<VehicleService> getAllServices() {
        return dao.findAll();
    }

    public VehicleService getServiceById(int id) {

        return dao.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Service record not found with ID: " + id));
    }

    public VehicleService updateService(
            int id, VehicleService updatedService) {

        VehicleService existingService = getServiceById(id);

        validateService(updatedService);
        validateStatus(updatedService.getServiceStatus());

        existingService.setCustomerName(updatedService.getCustomerName());
        existingService.setPhoneNumber(updatedService.getPhoneNumber());
        existingService.setVehicleNumber(updatedService.getVehicleNumber());
        existingService.setVehicleModel(updatedService.getVehicleModel());
        existingService.setServiceType(updatedService.getServiceType());
        existingService.setServiceCharge(updatedService.getServiceCharge());
        existingService.setServiceDate(updatedService.getServiceDate());
        existingService.setServiceStatus(
                updatedService.getServiceStatus().toUpperCase()
        );

        return dao.save(existingService);
    }

    public void deleteService(int id) {

        getServiceById(id);
        dao.deleteById(id);
    }

    public List<VehicleService> getServicesByVehicle(String number) {
        return dao.findByVehicleNumber(number);
    }

    public List<VehicleService> getServicesByStatus(String status) {

        validateStatus(status);
        return dao.findByStatus(status);
    }

    public List<VehicleService> getServicesByCustomer(String name) {
        return dao.findByCustomerName(name);
    }

    public List<VehicleService> getPendingServices() {
        return dao.findByStatus("PENDING");
    }

    private void validateService(VehicleService service) {

        if (service.getCustomerName() == null ||
                service.getCustomerName().isBlank()) {
            throw new RuntimeException("Customer name is required");
        }

        if (service.getVehicleNumber() == null ||
                service.getVehicleNumber().isBlank()) {
            throw new RuntimeException("Vehicle number is required");
        }

        if (service.getServiceCharge() < 0) {
            throw new RuntimeException("Service charge cannot be negative");
        }

        if (service.getServiceDate() == null) {
            throw new RuntimeException("Service date is required");
        }
    }

    private void validateStatus(String status) {

        if (status == null || status.isBlank()) {
            throw new RuntimeException("Service status is required");
        }

        String value = status.toUpperCase();

        if (!value.equals("PENDING") &&
                !value.equals("IN_PROGRESS") &&
                !value.equals("COMPLETED")) {

            throw new RuntimeException(
                    "Status must be PENDING, IN_PROGRESS or COMPLETED"
            );
        }
    }
}