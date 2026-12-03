package com.college.enrollment.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.enrollment.entity.Enrollment;
import com.college.enrollment.service.EnrollmentService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    @PostMapping
    public Enrollment createEnrollment(
            @Valid @RequestBody Enrollment enrollment) {

        return service.createEnrollment(enrollment);
    }

    @GetMapping
    public List<Enrollment> getAllEnrollments() {
        return service.getAllEnrollments();
    }

    @GetMapping("/{id}")
    public Enrollment getEnrollmentById(@PathVariable int id) {
        return service.getEnrollmentById(id);
    }

    @PutMapping("/{id}")
    public Enrollment updateEnrollment(
            @PathVariable int id,
            @Valid @RequestBody Enrollment enrollment) {

        return service.updateEnrollment(id, enrollment);
    }

    @DeleteMapping("/{id}")
    public String deleteEnrollment(@PathVariable int id) {

        service.deleteEnrollment(id);
        return "Enrollment deleted successfully";
    }

    @GetMapping("/course/{courseName}")
    public List<Enrollment> getEnrollmentsByCourse(
            @PathVariable String courseName) {

        return service.getEnrollmentsByCourse(courseName);
    }

    @GetMapping("/student/{email}")
    public Enrollment getEnrollmentByEmail(@PathVariable String email) {
        return service.getEnrollmentByEmail(email);
    }

    @GetMapping("/status/{status}")
    public List<Enrollment> getEnrollmentsByStatus(
            @PathVariable String status) {

        return service.getEnrollmentsByStatus(status);
    }

    @GetMapping("/pending-fees")
    public List<Enrollment> getPendingFeeEnrollments() {
        return service.getPendingFeeEnrollments();
    }
}