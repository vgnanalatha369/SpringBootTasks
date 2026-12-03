package com.college.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.college.hospital.entity.Patient;

public interface PatientRepository extends JpaRepository<Patient, Long> {

    List<Patient> findByDoctorName(String doctorName);

    List<Patient> findByDisease(String disease);

    List<Patient> findByPatientStatus(String patientStatus);

    List<Patient> findByAgeGreaterThan(int age);
}