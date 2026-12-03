package com.college.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.hospital.dao.PatientDAO;
import com.college.hospital.entity.Patient;

@Service
public class PatientService {

    private final PatientDAO patientDAO;

    public PatientService(PatientDAO patientDAO) {
        this.patientDAO = patientDAO;
    }

    public Patient addPatient(Patient patient) {
        return patientDAO.save(patient);
    }

    public List<Patient> getAllPatients() {
        return patientDAO.findAll();
    }

    public Patient getPatientById(Long id) {
        return patientDAO.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found with ID: " + id));
    }

    public Patient updatePatient(Long id, Patient patient) {

        Patient existingPatient = getPatientById(id);

        existingPatient.setPatientName(patient.getPatientName());
        existingPatient.setAge(patient.getAge());
        existingPatient.setGender(patient.getGender());
        existingPatient.setPhoneNumber(patient.getPhoneNumber());
        existingPatient.setDisease(patient.getDisease());
        existingPatient.setDoctorName(patient.getDoctorName());
        existingPatient.setAdmissionDate(patient.getAdmissionDate());
        existingPatient.setRoomNumber(patient.getRoomNumber());
        existingPatient.setPatientStatus(patient.getPatientStatus());

        return patientDAO.save(existingPatient);
    }

    public String deletePatient(Long id) {

        getPatientById(id);
        patientDAO.deleteById(id);

        return "Patient deleted successfully";
    }

    public List<Patient> getPatientsByDoctor(String doctorName) {
        return patientDAO.findByDoctorName(doctorName);
    }

    public List<Patient> getPatientsByDisease(String disease) {
        return patientDAO.findByDisease(disease);
    }

    public List<Patient> getPatientsByStatus(String status) {
        return patientDAO.findByPatientStatus(status);
    }

    public List<Patient> getPatientsAboveAge(int age) {
        return patientDAO.findByAgeGreaterThan(age);
    }
}