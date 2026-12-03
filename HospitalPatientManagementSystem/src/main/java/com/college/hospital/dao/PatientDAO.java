package com.college.hospital.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.college.hospital.entity.Patient;
import com.college.hospital.repository.PatientRepository;

@Repository
public class PatientDAO {

    private final PatientRepository patientRepository;

    public PatientDAO(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    public Patient save(Patient patient) {
        return patientRepository.save(patient);
    }

    public List<Patient> findAll() {
        return patientRepository.findAll();
    }

    public Optional<Patient> findById(Long id) {
        return patientRepository.findById(id);
    }

    public void deleteById(Long id) {
        patientRepository.deleteById(id);
    }

    public List<Patient> findByDoctorName(String doctorName) {
        return patientRepository.findByDoctorName(doctorName);
    }

    public List<Patient> findByDisease(String disease) {
        return patientRepository.findByDisease(disease);
    }

    public List<Patient> findByPatientStatus(String status) {
        return patientRepository.findByPatientStatus(status);
    }

    public List<Patient> findByAgeGreaterThan(int age) {
        return patientRepository.findByAgeGreaterThan(age);
    }
}