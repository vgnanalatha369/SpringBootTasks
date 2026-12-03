package com.college.hospital.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.college.hospital.entity.Patient;
import com.college.hospital.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/patients")
public class PatientController {

    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    @PostMapping
    public Patient addPatient(@Valid @RequestBody Patient patient) {
        return patientService.addPatient(patient);
    }

    @GetMapping
    public List<Patient> getAllPatients() {
        return patientService.getAllPatients();
    }

    @GetMapping("/{id}")
    public Patient getPatientById(@PathVariable Long id) {
        return patientService.getPatientById(id);
    }

    @PutMapping("/{id}")
    public Patient updatePatient(
            @PathVariable Long id,
            @Valid @RequestBody Patient patient) {

        return patientService.updatePatient(id, patient);
    }

    @DeleteMapping("/{id}")
    public String deletePatient(@PathVariable Long id) {
        return patientService.deletePatient(id);
    }

    @GetMapping("/doctor/{doctorName}")
    public List<Patient> getPatientsByDoctor(
            @PathVariable String doctorName) {

        return patientService.getPatientsByDoctor(doctorName);
    }

    @GetMapping("/disease/{disease}")
    public List<Patient> getPatientsByDisease(
            @PathVariable String disease) {

        return patientService.getPatientsByDisease(disease);
    }

    @GetMapping("/status/{status}")
    public List<Patient> getPatientsByStatus(
            @PathVariable String status) {

        return patientService.getPatientsByStatus(status);
    }

    @GetMapping("/age/above/{age}")
    public List<Patient> getPatientsAboveAge(
            @PathVariable int age) {

        return patientService.getPatientsAboveAge(age);
    }
}























